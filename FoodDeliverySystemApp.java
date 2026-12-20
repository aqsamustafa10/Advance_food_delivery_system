import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.ArcType;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;
import java.util.Optional;

public class FoodDeliverySystemApp extends Application {

    // =========================================================================
    // 1. DOMAIN MODELS (FoodItem, Order, Customer)
    // =========================================================================
    static class FoodItem {
        private int id;
        private String restaurantName;
        private String serviceArea;
        private String name;
        private double price;
        private String category;
        private double rating;
        private int prepTimeMins;
        private String chefBadge;
        private int calories;
        private boolean favorite;
        private boolean multiSelected;

        public FoodItem(int id, String restaurantName, String serviceArea, String name,
                        double price, String category, double rating, int prepTimeMins,
                        String chefBadge, int calories) {
            this.id = id;
            this.restaurantName = restaurantName;
            this.serviceArea = serviceArea;
            this.name = name;
            this.price = price;
            this.category = category;
            this.rating = rating;
            this.prepTimeMins = prepTimeMins;
            this.chefBadge = chefBadge;
            this.calories = calories;
            this.favorite = false;
            this.multiSelected = false;
        }

        public int getId() { return id; }
        public String getRestaurantName() { return restaurantName; }
        public String getServiceArea() { return serviceArea; }
        public String getName() { return name; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
        public String getCategory() { return category; }
        public double getRating() { return rating; }
        public int getPrepTimeMins() { return prepTimeMins; }
        public String getChefBadge() { return chefBadge; }
        public int getCalories() { return calories; }
        public boolean isFavorite() { return favorite; }
        public void toggleFavorite() { this.favorite = !this.favorite; }
        public boolean isMultiSelected() { return multiSelected; }
        public void setMultiSelected(boolean multiSelected) { this.multiSelected = multiSelected; }

        @Override
        public String toString() {
            return String.format("[#%d]  %-22s  |  %-15s  |  %-30s  |  Rs. %-5.0f  |  %-14s  |  ★ %.1f",
                    id, restaurantName, serviceArea, name, price, category, rating);
        }
    }

    static class Order {
        private int orderId;
        private int customerId;
        private String customerName;
        private String customerPhone;
        private String deliveryArea;
        private String fullAddress;
        private String famousLandmark;
        private String itemsSummary;
        private String chefNotes;
        private String dropoffStyle;
        private boolean includeCutlery;
        private double totalAmount;
        private String paymentMethod;
        private boolean urgent;
        private String status;
        private String riderName;
        private String riderPhone;
        private String riderBike;
        private double riderRating;
        private int etaMinutes;
        private String[] routeHubs;
        private int totalDistanceKm;

        public Order(int orderId, int customerId, String customerName, String customerPhone,
                     String deliveryArea, String fullAddress, String famousLandmark,
                     String itemsSummary, String chefNotes, String dropoffStyle, boolean includeCutlery,
                     double totalAmount, String paymentMethod, boolean urgent,
                     int etaMinutes, String[] routeHubs, int totalDistanceKm) {
            this.orderId = orderId;
            this.customerId = customerId;
            this.customerName = customerName;
            this.customerPhone = customerPhone;
            this.deliveryArea = deliveryArea;
            this.fullAddress = fullAddress;
            this.famousLandmark = famousLandmark;
            this.itemsSummary = itemsSummary;
            this.chefNotes = chefNotes.isEmpty() ? "Standard Chef Preparation" : chefNotes;
            this.dropoffStyle = dropoffStyle;
            this.includeCutlery = includeCutlery;
            this.totalAmount = totalAmount;
            this.paymentMethod = paymentMethod;
            this.urgent = urgent;
            this.status = "Order Confirmed";
            this.etaMinutes = etaMinutes;
            this.routeHubs = routeHubs;
            this.totalDistanceKm = totalDistanceKm;

            String[][] riders = {
                {"Kamran Ali", "0312-8844110", "KHI-4821 (Honda CD-70)", "4.9"},
                {"Zeeshan Raza", "0334-5599201", "KHI-9012 (Suzuki GD-110)", "4.8"},
                {"Farhan Siddiqui", "0301-7723490", "KHI-3194 (Honda CG-125)", "4.9"},
                {"Hamza Tariq", "0322-6610945", "KHI-7750 (Yamaha YBR)", "5.0"}
            };
            String[] assigned = riders[orderId % riders.length];
            this.riderName = assigned[0];
            this.riderPhone = assigned[1];
            this.riderBike = assigned[2];
            this.riderRating = Double.parseDouble(assigned[3]);
        }

        public int getOrderId() { return orderId; }
        public int getCustomerId() { return customerId; }
        public String getCustomerName() { return customerName; }
        public String getCustomerPhone() { return customerPhone; }
        public String getDeliveryArea() { return deliveryArea; }
        public String getFullAddress() { return fullAddress; }
        public String getFamousLandmark() { return famousLandmark; }
        public String getItemsSummary() { return itemsSummary; }
        public String getChefNotes() { return chefNotes; }
        public String getDropoffStyle() { return dropoffStyle; }
        public boolean isIncludeCutlery() { return includeCutlery; }
        public double getTotalAmount() { return totalAmount; }
        public String getPaymentMethod() { return paymentMethod; }
        public String getStatus() { return status; }
        public String getRiderName() { return riderName; }
        public String getRiderPhone() { return riderPhone; }
        public String getRiderBike() { return riderBike; }
        public double getRiderRating() { return riderRating; }
        public int getEtaMinutes() { return etaMinutes; }
        public String[] getRouteHubs() { return routeHubs; }
        public int getTotalDistanceKm() { return totalDistanceKm; }

        public String getFormattedRoutePath() {
            return String.join("  →  ", routeHubs) + "  (" + totalDistanceKm + " km)";
        }

        public void setStatus(String status) {
            this.status = status;
            if (status.equals("Kitchen Preparing")) {
                this.etaMinutes = Math.max(12, this.etaMinutes - 6);
            } else if (status.equals("Out for Delivery")) {
                this.etaMinutes = Math.max(7, this.etaMinutes / 2);
            } else if (status.equals("Delivered")) {
                this.etaMinutes = 0;
            }
        }

        @Override
        public String toString() {
            String speedTag = urgent ? "[EXPRESS]" : "[STANDARD]";
            return String.format("%s #%d | %s (%s) | %s | Rs. %.0f (%s) | %s",
                    speedTag, orderId, customerName, deliveryArea, itemsSummary, totalAmount, paymentMethod, status);
        }
    }

    static class Customer {
        private int id;
        private String username;
        private String password;
        private String name;
        private String phone;
        private String area;
        private String lastAddress;
        private String lastLandmark;
        private int totalOrders;

        public Customer(int id, String username, String password, String name, String phone,
                        String area, String lastAddress, String lastLandmark, int initialOrders) {
            this.id = id;
            this.username = username;
            this.password = password;
            this.name = name;
            this.phone = phone;
            this.area = area;
            this.lastAddress = lastAddress;
            this.lastLandmark = lastLandmark;
            this.totalOrders = initialOrders;
        }

        public int getId() { return id; }
        public String getUsername() { return username; }
        public String getPassword() { return password; }
        public String getName() { return name; }
        public String getPhone() { return phone; }
        public String getArea() { return area; }
        public String getLastAddress() { return lastAddress; }
        public String getLastLandmark() { return lastLandmark; }
        public int getTotalOrders() { return totalOrders; }

        public String getLoyaltyTier() {
            if (totalOrders >= 5) return "BLACK RESERVE VIP";
            if (totalOrders >= 2) return "GOLD CONNOISSEUR";
            return "SILVER MEMBER";
        }

        public void updateOrderDetails(String area, String addr, String landmark) {
            this.area = area;
            this.lastAddress = addr;
            this.lastLandmark = landmark;
            this.totalOrders++;
        }

        @Override
        public String toString() {
            return String.format("ID #%-4d | @%-10s | %-16s | %-13s | %-15s | Landmark: %-18s | %s (%d Orders)",
                    id, username, name, phone, area, lastLandmark, getLoyaltyTier(), totalOrders);
        }
    }

    // =========================================================================
    // 2. MANUAL DSA #1: SINGLY LINKED LIST (Menu & Cart)
    // =========================================================================
    static class CustomLinkedList {
        static class Node {
            FoodItem data;
            int quantity;
            Node next;
            Node(FoodItem data, int quantity) {
                this.data = data;
                this.quantity = quantity;
            }
        }

        private Node head;
        private int totalItemsCount;

        public void addOrIncrement(FoodItem item) {
            Node curr = head;
            while (curr != null) {
                if (curr.data.getId() == item.getId()) {
                    curr.quantity++;
                    totalItemsCount++;
                    return;
                }
                curr = curr.next;
            }
            Node newNode = new Node(item, 1);
            if (head == null) {
                head = newNode;
            } else {
                Node tail = head;
                while (tail.next != null) tail = tail.next;
                tail.next = newNode;
            }
            totalItemsCount++;
        }

        public void decrementOrRemove(int id) {
            if (head == null) return;
            if (head.data.getId() == id) {
                if (head.quantity > 1) head.quantity--;
                else head = head.next;
                totalItemsCount--;
                return;
            }
            Node curr = head;
            while (curr.next != null) {
                if (curr.next.data.getId() == id) {
                    if (curr.next.quantity > 1) curr.next.quantity--;
                    else curr.next = curr.next.next;
                    totalItemsCount--;
                    return;
                }
                curr = curr.next;
            }
        }

        public boolean removeById(int id) {
            if (head == null) return false;
            if (head.data.getId() == id) {
                totalItemsCount -= head.quantity;
                head = head.next;
                return true;
            }
            Node curr = head;
            while (curr.next != null) {
                if (curr.next.data.getId() == id) {
                    totalItemsCount -= curr.next.quantity;
                    curr.next = curr.next.next;
                    return true;
                }
                curr = curr.next;
            }
            return false;
        }

        public FoodItem[] toArray() {
            int uniqueCount = 0;
            Node c = head;
            while (c != null) { uniqueCount++; c = c.next; }

            FoodItem[] arr = new FoodItem[uniqueCount];
            Node curr = head;
            int idx = 0;
            while (curr != null) {
                arr[idx++] = curr.data;
                curr = curr.next;
            }
            return arr;
        }

        public void clear() {
            head = null;
            totalItemsCount = 0;
        }

        public Node getHead() { return head; }
        public int size() { return totalItemsCount; }
    }

    // =========================================================================
    // 3. MANUAL DSA #2: MERGE SORT (Price & Rating Sorting)
    // =========================================================================
    static class MergeSortHelper {
        public static void sortByPrice(FoodItem[] arr, boolean ascending) {
            if (arr == null || arr.length < 2) return;
            int mid = arr.length / 2;
            FoodItem[] left = new FoodItem[mid];
            FoodItem[] right = new FoodItem[arr.length - mid];

            for (int i = 0; i < mid; i++) left[i] = arr[i];
            for (int i = mid; i < arr.length; i++) right[i - mid] = arr[i];

            sortByPrice(left, ascending);
            sortByPrice(right, ascending);

            int i = 0, j = 0, k = 0;
            while (i < left.length && j < right.length) {
                boolean pickLeft = ascending
                        ? (left[i].getPrice() <= right[j].getPrice())
                        : (left[i].getPrice() >= right[j].getPrice());
                arr[k++] = pickLeft ? left[i++] : right[j++];
            }
            while (i < left.length) arr[k++] = left[i++];
            while (j < right.length) arr[k++] = right[j++];
        }

        public static void sortByRating(FoodItem[] arr) {
            if (arr == null || arr.length < 2) return;
            int mid = arr.length / 2;
            FoodItem[] left = new FoodItem[mid];
            FoodItem[] right = new FoodItem[arr.length - mid];

            for (int i = 0; i < mid; i++) left[i] = arr[i];
            for (int i = mid; i < arr.length; i++) right[i - mid] = arr[i];

            sortByRating(left);
            sortByRating(right);

            int i = 0, j = 0, k = 0;
            while (i < left.length && j < right.length) {
                if (left[i].getRating() >= right[j].getRating()) arr[k++] = left[i++];
                else arr[k++] = right[j++];
            }
            while (i < left.length) arr[k++] = left[i++];
            while (j < right.length) arr[k++] = right[j++];
        }
    }

    // =========================================================================
    // 4. MANUAL DSA #3: BINARY SEARCH TREE (Customer Accounts & Auth)
    // =========================================================================
    static class BinarySearchTree {
        private static class TreeNode {
            Customer data;
            TreeNode left, right;
            TreeNode(Customer data) { this.data = data; }
        }

        private TreeNode root;

        public void insert(Customer customer) {
            root = insertRec(root, customer);
        }

        private TreeNode insertRec(TreeNode node, Customer customer) {
            if (node == null) return new TreeNode(customer);
            if (customer.getId() < node.data.getId()) node.left = insertRec(node.left, customer);
            else if (customer.getId() > node.data.getId()) node.right = insertRec(node.right, customer);
            return node;
        }

        public Customer findByUsername(String username) {
            return searchUsernameRec(root, username);
        }

        private Customer searchUsernameRec(TreeNode node, String username) {
            if (node == null) return null;
            if (node.data.getUsername().equalsIgnoreCase(username)) return node.data;
            Customer leftRes = searchUsernameRec(node.left, username);
            if (leftRes != null) return leftRes;
            return searchUsernameRec(node.right, username);
        }

        public Customer authenticate(String username, String password) {
            Customer c = findByUsername(username);
            if (c != null && c.getPassword().equals(password)) return c;
            return null;
        }

        public Customer findByPhone(String phone) {
            return searchPhoneRec(root, phone);
        }

        private Customer searchPhoneRec(TreeNode node, String phone) {
            if (node == null) return null;
            if (node.data.getPhone().equals(phone)) return node.data;
            Customer leftRes = searchPhoneRec(node.left, phone);
            if (leftRes != null) return leftRes;
            return searchPhoneRec(node.right, phone);
        }

        public String getInOrderRecords() {
            StringBuilder sb = new StringBuilder();
            inOrder(root, sb);
            return sb.length() == 0 ? "No registered guests yet." : sb.toString();
        }

        private void inOrder(TreeNode node, StringBuilder sb) {
            if (node != null) {
                inOrder(node.left, sb);
                sb.append(node.data.toString()).append("\n");
                inOrder(node.right, sb);
            }
        }
    }

    // =========================================================================
    // 5. MANUAL DSA #4: FIFO QUEUE (Standard Orders)
    // =========================================================================
    static class CustomQueue {
        private static class Node {
            Order data;
            Node next;
            Node(Order data) { this.data = data; }
        }

        private Node front, rear;
        private int size;

        public void enqueue(Order order) {
            Node node = new Node(order);
            if (rear == null) front = rear = node;
            else {
                rear.next = node;
                rear = node;
            }
            size++;
        }

        public Order dequeue() {
            if (front == null) return null;
            Order data = front.data;
            front = front.next;
            if (front == null) rear = null;
            size--;
            return data;
        }

        public boolean isEmpty() { return front == null; }
        public int size() { return size; }

        public Order[] toArray() {
            Order[] arr = new Order[size];
            Node curr = front;
            int idx = 0;
            while (curr != null) {
                arr[idx++] = curr.data;
                curr = curr.next;
            }
            return arr;
        }
    }

    // =========================================================================
    // 6. MANUAL DSA #5: MIN-HEAP PRIORITY QUEUE (Express Deliveries)
    // =========================================================================
    static class MinHeapPriorityQueue {
        private Order[] heap;
        private int size;

        public MinHeapPriorityQueue(int capacity) {
            heap = new Order[capacity];
            size = 0;
        }

        public void insert(Order order) {
            if (size >= heap.length) return;
            heap[size] = order;
            int idx = size;
            size++;

            while (idx > 0 && heap[idx].getOrderId() < heap[(idx - 1) / 2].getOrderId()) {
                swap(idx, (idx - 1) / 2);
                idx = (idx - 1) / 2;
            }
        }

        public Order extractMin() {
            if (size == 0) return null;
            Order min = heap[0];
            heap[0] = heap[size - 1];
            size--;
            heapify(0);
            return min;
        }

        private void heapify(int i) {
            int smallest = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < size && heap[left].getOrderId() < heap[smallest].getOrderId()) smallest = left;
            if (right < size && heap[right].getOrderId() < heap[smallest].getOrderId()) smallest = right;

            if (smallest != i) {
                swap(i, smallest);
                heapify(smallest);
            }
        }

        private void swap(int i, int j) {
            Order temp = heap[i];
            heap[i] = heap[j];
            heap[j] = temp;
        }

        public boolean isEmpty() { return size == 0; }
        public int size() { return size; }

        public Order[] toArray() {
            Order[] arr = new Order[size];
            for (int i = 0; i < size; i++) arr[i] = heap[i];
            return arr;
        }
    }

    // =========================================================================
    // 7. MANUAL DSA #6: LIFO STACK (Order History)
    // =========================================================================
    static class CustomStack {
        private static class Node {
            Order data;
            Node next;
            Node(Order data) { this.data = data; }
        }

        private Node top;
        private int size;

        public void push(Order order) {
            Node node = new Node(order);
            node.next = top;
            top = node;
            size++;
        }

        public Order pop() {
            if (top == null) return null;
            Order data = top.data;
            top = top.next;
            size--;
            return data;
        }

        public int size() { return size; }

        public Order[] toArray() {
            Order[] arr = new Order[size];
            Node curr = top;
            int idx = 0;
            while (curr != null) {
                arr[idx++] = curr.data;
                curr = curr.next;
            }
            return arr;
        }
    }

    // =========================================================================
    // 8. MANUAL DSA #7: WEIGHTED GRAPH + DIJKSTRA (Delivery Routes & ETA)
    // =========================================================================
    static class DeliveryGraph {
        private final String[] hubs = {
            "Central Kitchen Hub",
            "Korangi",
            "Gulshan-e-Iqbal",
            "North Nazimabad",
            "Clifton",
            "DHA Phase 6",
            "PECHS"
        };
        private final int[][] matrix;

        public DeliveryGraph() {
            int n = hubs.length;
            matrix = new int[n][n];
            addRoad(0, 6, 4);
            addRoad(0, 2, 6);
            addRoad(6, 1, 7);
            addRoad(6, 4, 6);
            addRoad(2, 3, 5);
            addRoad(4, 5, 4);
            addRoad(5, 1, 8);
        }

        private void addRoad(int u, int v, int km) {
            matrix[u][v] = km;
            matrix[v][u] = km;
        }

        public String[] getDeliveryAreas() {
            String[] areas = new String[hubs.length - 1];
            for (int i = 1; i < hubs.length; i++) areas[i - 1] = hubs[i];
            return areas;
        }

        public int computeEtaMinutes(String destination, boolean isUrgent) {
            int dist = computeShortestDistance(destination);
            int baseEta = dist * 2 + 14;
            return isUrgent ? Math.max(15, baseEta - 10) : baseEta;
        }

        public int computeShortestDistance(String destination) {
            int n = hubs.length;
            int destIdx = -1;
            for (int i = 0; i < n; i++) {
                if (hubs[i].equalsIgnoreCase(destination)) {
                    destIdx = i;
                    break;
                }
            }
            if (destIdx == -1) return 10;

            int[] dist = new int[n];
            boolean[] visited = new boolean[n];
            for (int i = 0; i < n; i++) dist[i] = Integer.MAX_VALUE;
            dist[0] = 0;

            for (int count = 0; count < n - 1; count++) {
                int u = -1, min = Integer.MAX_VALUE;
                for (int i = 0; i < n; i++) {
                    if (!visited[i] && dist[i] < min) {
                        min = dist[i];
                        u = i;
                    }
                }
                if (u == -1) break;
                visited[u] = true;

                for (int v = 0; v < n; v++) {
                    if (!visited[v] && matrix[u][v] > 0 && dist[u] != Integer.MAX_VALUE
                            && dist[u] + matrix[u][v] < dist[v]) {
                        dist[v] = dist[u] + matrix[u][v];
                    }
                }
            }
            return dist[destIdx];
        }

        public String[] computeShortestHubSequence(String destination) {
            int n = hubs.length;
            int destIdx = -1;
            for (int i = 0; i < n; i++) {
                if (hubs[i].equalsIgnoreCase(destination)) {
                    destIdx = i;
                    break;
                }
            }
            if (destIdx == -1) return new String[]{"Central Kitchen Hub", destination};

            int[] dist = new int[n];
            boolean[] visited = new boolean[n];
            int[] parent = new int[n];

            for (int i = 0; i < n; i++) {
                dist[i] = Integer.MAX_VALUE;
                parent[i] = -1;
            }
            dist[0] = 0;

            for (int count = 0; count < n - 1; count++) {
                int u = -1, min = Integer.MAX_VALUE;
                for (int i = 0; i < n; i++) {
                    if (!visited[i] && dist[i] < min) {
                        min = dist[i];
                        u = i;
                    }
                }
                if (u == -1) break;
                visited[u] = true;

                for (int v = 0; v < n; v++) {
                    if (!visited[v] && matrix[u][v] > 0 && dist[u] != Integer.MAX_VALUE
                            && dist[u] + matrix[u][v] < dist[v]) {
                        dist[v] = dist[u] + matrix[u][v];
                        parent[v] = u;
                    }
                }
            }

            int count = 0;
            int curr = destIdx;
            while (curr != -1) {
                count++;
                curr = parent[curr];
            }
            String[] seq = new String[count];
            curr = destIdx;
            for (int i = count - 1; i >= 0; i--) {
                seq[i] = hubs[curr];
                curr = parent[curr];
            }
            return seq;
        }
    }

    // =========================================================================
    // 9. SYSTEM STATE & LUXURY OBSIDIAN + CHAMPAGNE GOLD PALETTE
    // =========================================================================
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    private Customer loggedInCustomer = null;
    private Order activeTrackedOrder = null;

    private String selectedCategory = "All";
    private String appliedPromoCode = "";

    private final CustomLinkedList menuList = new CustomLinkedList();
    private final CustomLinkedList cartList = new CustomLinkedList();
    private final BinarySearchTree customerTree = new BinarySearchTree();
    private final CustomQueue standardQueue = new CustomQueue();
    private final MinHeapPriorityQueue urgentHeap = new MinHeapPriorityQueue(250);
    private final CustomStack historyStack = new CustomStack();
    private final DeliveryGraph deliveryGraph = new DeliveryGraph();

    private int nextCustomerId = 1004;
    private int nextFoodId = 145;
    private int nextOrderId = 5001;
    private double totalRevenue = 0;

    // Color Palette
    private static final String OBSIDIAN_BG = "#121215";
    private static final String OBSIDIAN_CARD = "#1e1e24";
    private static final String WARM_IVORY_BG = "#f7f5f0";
    private static final String CHAMPAGNE_GOLD = "#c88a2b";
    private static final String ROYAL_BURGUNDY = "#9f1239";
    private static final String EMERALD_GREEN = "#047857";
    private static final String DEEP_CHARCOAL = "#18181b";

    // Root Gateways
    private StackPane rootGateway;
    private BorderPane authLandingView;
    private BorderPane customerPortalShell;
    private BorderPane adminPortalShell;

    // Customer Workspace Switcher
    private StackPane customerContentStack;
    private VBox userMenuView;
    private VBox userTrackingView;
    private Button navUserBtn;
    private Button navTrackingBtn;
    private Label sidebarUserNameLbl;
    private Label sidebarUserZoneLbl;
    private Label sidebarTierBadgeLbl;

    // Clean Consumer Header Widgets
    private Label welcomeHeaderLbl;
    private Label activeZoneHeaderLbl;
    private Button headerBatchAddBtn;
    private Button headerCartBtn;

    // User Portal Widgets
    private FlowPane menuCardsGrid;
    private HBox categoryButtonsRow;
    private ComboBox<String> userAreaFilterCombo;
    private ComboBox<String> restaurantFilterCombo;
    private TextField searchInput;
    private VBox cartDrawerPanel;
    private VBox cartItemsContainer;
    private Label cartSubtotalLabel;
    private Label cartDiscountLabel;
    private Label cartDeliveryFeeLabel;
    private Label cartGrandTotalLabel;

    // Checkout Pre-fill Fields
    private TextField txtCustName;
    private TextField txtCustPhone;
    private ComboBox<String> checkoutAreaCombo;
    private TextField txtFullAddress;
    private TextField txtFamousLandmark;
    private TextField txtChefNotes;

    // Elite Order Tracking View Widgets + Visual GPS Route Radar
    private ListView<Order> userHistoryListView;
    private Label step1Lbl, step2Lbl, step3Lbl, step4Lbl;
    private Label trackEtaBadgeLbl;
    private Label trackRiderNameLbl;
    private Label trackRiderMetaLbl;
    private Label trackAddressMetaLbl;
    private Canvas gpsRadarCanvas;
    private TextArea trackingRouteInspector;

    // Admin Portal Widgets
    private ListView<FoodItem> adminMenuListView;
    private ListView<Order> adminUrgentListView;
    private ListView<Order> adminNormalListView;
    private TextArea selectedOrderInspector;
    private TextArea customerBstArea;
    private TextArea businessAnalyticsArea;
    private Label kpiMenuCount;
    private Label kpiUrgentCount;
    private Label kpiNormalCount;
    private Label kpiRevenue;

    @Override
    public void start(Stage stage) {
        loadExpandedDataset();

        authLandingView = buildUnifiedAuthScreen();
        customerPortalShell = buildCustomerShell();
        adminPortalShell = buildAdminShell();

        rootGateway = new StackPane(authLandingView, customerPortalShell, adminPortalShell);
        rootGateway.setStyle("-fx-font-family: 'Segoe UI';");

        showGatewayScreen(0);

        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double appWidth = Math.min(1380, screenBounds.getWidth() * 0.94);
        double appHeight = Math.min(835, screenBounds.getHeight() * 0.91);

        Scene scene = new Scene(rootGateway, appWidth, appHeight);
        stage.setTitle("BiteSwift Royale — Michelin-Grade Dining & Concierge Delivery");
        stage.setScene(scene);
        stage.setX(screenBounds.getMinX() + (screenBounds.getWidth() - appWidth) / 2);
        stage.setY(screenBounds.getMinY() + (screenBounds.getHeight() - appHeight) / 2);
        stage.show();
    }

    private void showGatewayScreen(int screenIndex) {
        authLandingView.setVisible(screenIndex == 0);
        customerPortalShell.setVisible(screenIndex == 1);
        adminPortalShell.setVisible(screenIndex == 2);
    }

    private void logoutToLoginScreen() {
        loggedInCustomer = null;
        activeTrackedOrder = null;
        cartList.clear();
        appliedPromoCode = "";
        showGatewayScreen(0);
    }

    // =========================================================================
    // UNIFIED SINGLE LOGIN & ACCOUNT REGISTRATION GATEWAY
    // =========================================================================
    private BorderPane buildUnifiedAuthScreen() {
        BorderPane authRoot = new BorderPane();
        authRoot.setStyle("-fx-background-color: " + OBSIDIAN_BG + ";");

        HBox splitContainer = new HBox(0);
        splitContainer.setAlignment(Pos.CENTER);

        // LEFT LUXURY BRAND SHOWCASE PANEL
        VBox brandHero = new VBox(18);
        brandHero.setPrefWidth(490);
        brandHero.setMaxWidth(490);
        brandHero.setPadding(new Insets(48, 44, 48, 44));
        brandHero.setAlignment(Pos.CENTER_LEFT);
        brandHero.setStyle("-fx-background-color: linear-gradient(to bottom right, #18181b, #292014); -fx-border-color: #3f3f46; -fx-border-width: 0 1 0 0;");

        Label crownBadge = new Label("★  EXECUTIVE CULINARY CONCIERGE");
        crownBadge.setPadding(new Insets(6, 14, 6, 14));
        crownBadge.setStyle("-fx-background-color: rgba(200, 138, 43, 0.18); -fx-text-fill: #fbbf24; -fx-font-weight: bold; -fx-font-size: 11px; -fx-background-radius: 20; -fx-border-color: #c88a2b; -fx-border-radius: 20;");

        Label heroTitle = new Label("BITESWIFT\nROYALE");
        heroTitle.setTextFill(Color.web("#ffffff"));
        heroTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 44));

        Label heroSubtitle = new Label("Signature dishes from 22 premier restaurants across Karachi, delivered with live GPS rider tracking, bespoke chef customization, and VIP loyalty rewards.");
        heroSubtitle.setTextFill(Color.web("#d4d4d8"));
        heroSubtitle.setFont(Font.font("Segoe UI", 14));
        heroSubtitle.setWrapText(true);

        Separator goldSep = new Separator();
        goldSep.setStyle("-fx-opacity: 0.25;");

        VBox perksList = new VBox(12);
        perksList.getChildren().addAll(
            createAuthPerkRow("✦", "Curated Multi-Zone Dining", "44 chef-crafted dishes across DHA, Clifton, PECHS, Gulshan, Korangi & North Nazimabad."),
            createAuthPerkRow("✦", "Live GPS Rider Radar & Landmark Delivery", "Visual route telemetry with rider contact, vehicle plate & landmark pinpointing."),
            createAuthPerkRow("✦", "Royale VIP Loyalty & Digital Checkout", "Unlock Gold & Black Reserve status; pay via COD, EasyPaisa, JazzCash, or Bank Card.")
        );

        brandHero.getChildren().addAll(crownBadge, heroTitle, heroSubtitle, goldSep, perksList);

        // RIGHT UNIFIED AUTHENTICATION CARD
        VBox rightAuthArea = new VBox();
        rightAuthArea.setAlignment(Pos.CENTER);
        HBox.setHgrow(rightAuthArea, Priority.ALWAYS);
        rightAuthArea.setPadding(new Insets(30));

        VBox authCard = new VBox(14);
        authCard.setPrefWidth(455);
        authCard.setMaxWidth(455);
        authCard.setPadding(new Insets(26, 30, 26, 30));
        authCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 16; -fx-border-color: #e4e4e7; -fx-border-radius: 16;");
        authCard.setEffect(createDropShadow(24, 0.45));

        Label cardHeading = new Label("Welcome to BiteSwift Royale");
        cardHeading.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        cardHeading.setTextFill(Color.web(DEEP_CHARCOAL));

        Label cardSub = new Label("Sign in with your credentials or create a new member account.");
        cardSub.setFont(Font.font("Segoe UI", 12));
        cardSub.setTextFill(Color.web("#71717a"));

        HBox modeToggleRow = new HBox(8);
        Button tabSignInBtn = new Button("Sign In");
        Button tabRegisterBtn = new Button("Create Account");
        HBox.setHgrow(tabSignInBtn, Priority.ALWAYS);
        HBox.setHgrow(tabRegisterBtn, Priority.ALWAYS);
        tabSignInBtn.setMaxWidth(Double.MAX_VALUE);
        tabRegisterBtn.setMaxWidth(Double.MAX_VALUE);

        // --- FORM 1: UNIFIED SIGN IN ---
        VBox signInForm = new VBox(12);
        Label lblLoginUser = new Label("Username / ID");
        lblLoginUser.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        TextField txtLoginUser = new TextField();
        txtLoginUser.setPromptText("Enter your username (e.g. bilal or admin)");
        txtLoginUser.setStyle("-fx-padding: 9 12; -fx-background-radius: 8;");

        Label lblLoginPass = new Label("Password");
        lblLoginPass.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        PasswordField txtLoginPass = new PasswordField();
        txtLoginPass.setPromptText("Enter your password");
        txtLoginPass.setStyle("-fx-padding: 9 12; -fx-background-radius: 8;");

        Button btnSubmitLogin = createShadowButton("ENTER BITESWIFT ROYALE  →", CHAMPAGNE_GOLD);
        btnSubmitLogin.setMaxWidth(Double.MAX_VALUE);
        btnSubmitLogin.setPadding(new Insets(12));
        btnSubmitLogin.setStyle("-fx-background-color: " + DEEP_CHARCOAL + "; -fx-text-fill: #fbbf24; -fx-font-weight: bold; -fx-font-size: 13px; -fx-background-radius: 10; -fx-cursor: hand;");

        VBox demoHintBox = new VBox(3);
        demoHintBox.setPadding(new Insets(10, 12, 10, 12));
        demoHintBox.setStyle("-fx-background-color: #fafaf9; -fx-background-radius: 8; -fx-border-color: #e4e4e7; -fx-border-radius: 8;");
        Label hintHdr = new Label("Quick Access Credentials:");
        hintHdr.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        hintHdr.setTextFill(Color.web("#3f3f46"));
        Label hintBody = new Label("• Guest Member:  user: bilal   |   pass: 1234\n• Admin Console:  user: admin  |   pass: admin123");
        hintBody.setFont(Font.font("Segoe UI", 11));
        hintBody.setTextFill(Color.web("#52525b"));
        demoHintBox.getChildren().addAll(hintHdr, hintBody);

        signInForm.getChildren().addAll(lblLoginUser, txtLoginUser, lblLoginPass, txtLoginPass, btnSubmitLogin, demoHintBox);

        // --- FORM 2: NEW USER REGISTRATION ---
        VBox registerForm = new VBox(9);
        registerForm.setVisible(false);
        registerForm.setManaged(false);

        TextField txtRegName = new TextField();
        txtRegName.setPromptText("Full Name (e.g. Zohaib Shahzad)");

        TextField txtRegPhone = new TextField();
        txtRegPhone.setPromptText("Mobile Number (e.g. 0300-1234567)");

        HBox regCredRow = new HBox(8);
        TextField txtRegUser = new TextField();
        txtRegUser.setPromptText("Choose Username / ID");
        HBox.setHgrow(txtRegUser, Priority.ALWAYS);

        PasswordField txtRegPass = new PasswordField();
        txtRegPass.setPromptText("Create Password");
        HBox.setHgrow(txtRegPass, Priority.ALWAYS);
        regCredRow.getChildren().addAll(txtRegUser, txtRegPass);

        ComboBox<String> regZoneCombo = new ComboBox<>();
        regZoneCombo.getItems().addAll(deliveryGraph.getDeliveryAreas());
        regZoneCombo.setValue("Korangi");
        regZoneCombo.setMaxWidth(Double.MAX_VALUE);

        TextField txtRegAddress = new TextField();
        txtRegAddress.setPromptText("Complete Street Address (House/Flat #, Street, Block)");

        TextField txtRegLandmark = new TextField();
        txtRegLandmark.setPromptText("Famous Place / Landmark Near House");

        Button btnSubmitRegister = createShadowButton("CREATE ACCOUNT & ENTER  →", EMERALD_GREEN);
        btnSubmitRegister.setMaxWidth(Double.MAX_VALUE);
        btnSubmitRegister.setPadding(new Insets(11));
        btnSubmitRegister.setStyle("-fx-background-color: " + EMERALD_GREEN + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px; -fx-background-radius: 10; -fx-cursor: hand;");

        registerForm.getChildren().addAll(txtRegName, txtRegPhone, regCredRow, regZoneCombo, txtRegAddress, txtRegLandmark, btnSubmitRegister);

        String activeTabStyle = "-fx-background-color: " + CHAMPAGNE_GOLD + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 12px; -fx-padding: 8; -fx-background-radius: 8; -fx-cursor: hand;";
        String inactiveTabStyle = "-fx-background-color: #f4f4f5; -fx-text-fill: #52525b; -fx-font-weight: bold; -fx-font-size: 12px; -fx-padding: 8; -fx-background-radius: 8; -fx-cursor: hand;";
        tabSignInBtn.setStyle(activeTabStyle);
        tabRegisterBtn.setStyle(inactiveTabStyle);

        tabSignInBtn.setOnAction(e -> {
            tabSignInBtn.setStyle(activeTabStyle);
            tabRegisterBtn.setStyle(inactiveTabStyle);
            signInForm.setVisible(true);
            signInForm.setManaged(true);
            registerForm.setVisible(false);
            registerForm.setManaged(false);
        });

        tabRegisterBtn.setOnAction(e -> {
            tabRegisterBtn.setStyle(activeTabStyle);
            tabSignInBtn.setStyle(inactiveTabStyle);
            registerForm.setVisible(true);
            registerForm.setManaged(true);
            signInForm.setVisible(false);
            signInForm.setManaged(false);
        });

        modeToggleRow.getChildren().addAll(tabSignInBtn, tabRegisterBtn);
        authCard.getChildren().addAll(cardHeading, cardSub, modeToggleRow, signInForm, registerForm);
        rightAuthArea.getChildren().add(authCard);

        splitContainer.getChildren().addAll(brandHero, rightAuthArea);
        authRoot.setCenter(splitContainer);

        // --- UNIFIED SIGN IN HANDLER ---
        btnSubmitLogin.setOnAction(e -> {
            String u = txtLoginUser.getText().trim();
            String p = txtLoginPass.getText().trim();

            if (u.isEmpty() || p.isEmpty()) {
                alert("Missing Credentials", "Please enter both Username/ID and Password.");
                return;
            }

            if (u.equalsIgnoreCase(ADMIN_USERNAME) && p.equals(ADMIN_PASSWORD)) {
                loggedInCustomer = null;
                txtLoginUser.clear();
                txtLoginPass.clear();
                refreshAllUI();
                showGatewayScreen(2);
                return;
            }

            Customer matched = customerTree.authenticate(u, p);
            if (matched != null) {
                loggedInCustomer = matched;
                txtLoginUser.clear();
                txtLoginPass.clear();
                populateCustomerSessionUI(matched);
                refreshAllUI();
                switchCustomerTab(1);
                showGatewayScreen(1);
            } else {
                alert("Invalid Login", "Incorrect Username or Password.\nTry 'bilal' / '1234', 'admin' / 'admin123', or create a new account.");
            }
        });

        // --- NEW USER REGISTRATION HANDLER ---
        btnSubmitRegister.setOnAction(e -> {
            String fullName = txtRegName.getText().trim();
            String phone = txtRegPhone.getText().trim();
            String username = txtRegUser.getText().trim();
            String password = txtRegPass.getText().trim();
            String zone = regZoneCombo.getValue();
            String addr = txtRegAddress.getText().trim();
            String landmark = txtRegLandmark.getText().trim();

            if (fullName.isEmpty() || phone.isEmpty() || username.isEmpty() || password.isEmpty()
                    || addr.isEmpty() || landmark.isEmpty()) {
                alert("Complete Registration Required", "Please fill in all fields including your Street Address and Famous Landmark.");
                return;
            }

            if (username.equalsIgnoreCase(ADMIN_USERNAME) || customerTree.findByUsername(username) != null) {
                alert("Username Unavailable", "That Username/ID is already taken. Please choose another.");
                return;
            }

            Customer created = new Customer(nextCustomerId++, username, password, fullName, phone, zone, addr, landmark, 0);
            customerTree.insert(created);

            txtRegName.clear(); txtRegPhone.clear(); txtRegUser.clear();
            txtRegPass.clear(); txtRegAddress.clear(); txtRegLandmark.clear();

            loggedInCustomer = created;
            populateCustomerSessionUI(created);
            refreshAllUI();
            switchCustomerTab(1);
            showGatewayScreen(1);
            alert("Welcome to BiteSwift Royale!", "Account created for " + fullName + "!\nYour delivery address, landmark, and Silver Member status are active.");
        });

        return authRoot;
    }

    private HBox createAuthPerkRow(String icon, String title, String desc) {
        HBox row = new HBox(12);
        row.setAlignment(Pos.TOP_LEFT);
        Label iconLbl = new Label(icon);
        iconLbl.setTextFill(Color.web("#fbbf24"));
        iconLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));

        VBox textCol = new VBox(2);
        Label tLbl = new Label(title);
        tLbl.setTextFill(Color.web("#ffffff"));
        tLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        Label dLbl = new Label(desc);
        dLbl.setTextFill(Color.web("#a1a1aa"));
        dLbl.setFont(Font.font("Segoe UI", 11.5));
        dLbl.setWrapText(true);
        textCol.getChildren().addAll(tLbl, dLbl);

        row.getChildren().addAll(iconLbl, textCol);
        return row;
    }

    private void populateCustomerSessionUI(Customer c) {
        sidebarUserNameLbl.setText(c.getName());
        sidebarUserZoneLbl.setText("📍 " + c.getArea() + " • @" + c.getUsername());
        sidebarTierBadgeLbl.setText("★ " + c.getLoyaltyTier() + " (" + c.getTotalOrders() + " Orders)");
        welcomeHeaderLbl.setText("Welcome back, " + c.getName());
        activeZoneHeaderLbl.setText("📍 " + c.getArea());

        txtCustName.setText(c.getName());
        txtCustPhone.setText(c.getPhone());
        checkoutAreaCombo.setValue(c.getArea());
        txtFullAddress.setText(c.getLastAddress());
        txtFamousLandmark.setText(c.getLastLandmark());
    }

    // =========================================================================
    // DATASET INITIALIZATION (44 SIGNATURE DISHES WITH CHEF NOTES & CALORIES)
    // =========================================================================
    private void loadExpandedDataset() {
        // Zone 1: Korangi
        menuList.addOrIncrement(new FoodItem(101, "Karachi Biryani House", "Korangi", "Special Beef Nalli Biryani", 580, "Desi", 4.9, 25, "Slow-Cooked Marrow", 740));
        menuList.addOrIncrement(new FoodItem(102, "Karachi Biryani House", "Korangi", "Chicken Tikka Masala Biryani", 520, "Desi", 4.7, 20, "Charcoal Smoked", 680));
        menuList.addOrIncrement(new FoodItem(103, "Meerath Kabab House", "Korangi", "Charcoal Bihari Boti & Puri", 890, "BBQ", 4.8, 30, "24h Papaya Marinade", 620));
        menuList.addOrIncrement(new FoodItem(104, "Meerath Kabab House", "Korangi", "Beef Malai Roll Paratha", 380, "Fast Food", 4.7, 15, "Flaky Tawa Paratha", 510));
        menuList.addOrIncrement(new FoodItem(105, "Crunch Burger Co.", "Korangi", "Zinger Crunch Double Burger", 640, "Burgers", 4.6, 20, "Crispy Buttermilk", 790));
        menuList.addOrIncrement(new FoodItem(106, "Crunch Burger Co.", "Korangi", "Peri-Peri Loaded Cheese Fries", 420, "Fast Food", 4.5, 15, "Aged Cheddar Sauce", 560));
        menuList.addOrIncrement(new FoodItem(107, "Al-Madina Shinwari", "Korangi", "Dumba Namkeen Karahi (Half)", 1550, "Desi", 4.8, 35, "Pure Lamb Fat Roast", 920));
        menuList.addOrIncrement(new FoodItem(108, "Korangi Broast Corner", "Korangi", "Crispy Masala Quarter Broast", 490, "Fast Food", 4.6, 18, "Pressure Fried", 610));

        // Zone 2: Gulshan-e-Iqbal
        menuList.addOrIncrement(new FoodItem(109, "Burger Lab", "Gulshan-e-Iqbal", "Firehouse Double Smash Burger", 990, "Burgers", 4.9, 22, "Smashed Prime Beef", 820));
        menuList.addOrIncrement(new FoodItem(110, "Burger Lab", "Gulshan-e-Iqbal", "The Doppler Quadra Beef Burger", 1250, "Burgers", 4.8, 25, "Signature Secret Sauce", 980));
        menuList.addOrIncrement(new FoodItem(111, "Burger Lab", "Gulshan-e-Iqbal", "Loaded Truffle Animal Fries", 650, "Fast Food", 4.7, 15, "Truffle Oil & Jalapeno", 590));
        menuList.addOrIncrement(new FoodItem(112, "Kababjees", "Gulshan-e-Iqbal", "Chicken Makhni Handi (Half)", 1420, "Desi", 4.8, 35, "Velvety Butter Gravy", 840));
        menuList.addOrIncrement(new FoodItem(113, "Kababjees", "Gulshan-e-Iqbal", "Reshmi Seekh Kabab Platter", 1180, "BBQ", 4.7, 28, "Melt-in-Mouth Mince", 690));
        menuList.addOrIncrement(new FoodItem(114, "Bamboo Wok", "Gulshan-e-Iqbal", "Kung Pao Chicken & Egg Rice", 980, "Chinese", 4.6, 25, "Roasted Cashew Wok", 710));
        menuList.addOrIncrement(new FoodItem(115, "14th Street Pizza", "Gulshan-e-Iqbal", "12-Inch Original Crust Pepperoni", 1690, "Pizza", 4.7, 28, "100% Mozzarella Pull", 950));

        // Zone 3: DHA Phase 6
        menuList.addOrIncrement(new FoodItem(116, "Kolachi", "DHA Phase 6", "Chicken Malai Boti Platter", 1650, "BBQ", 4.9, 30, "Cream & Green Chili", 730));
        menuList.addOrIncrement(new FoodItem(117, "Kolachi", "DHA Phase 6", "Mutton Peshawari Karahi", 2250, "Desi", 4.9, 40, "Black Pepper & Tomato", 960));
        menuList.addOrIncrement(new FoodItem(118, "Xander's Cafe", "DHA Phase 6", "Grilled Tarragon Chicken Steak", 1950, "Continental", 4.8, 30, "French Herb Jus", 640));
        menuList.addOrIncrement(new FoodItem(119, "Xander's Cafe", "DHA Phase 6", "Creamy Penne Alfredo Pasta", 1480, "Continental", 4.7, 25, "Parmesan Reggiano", 780));
        menuList.addOrIncrement(new FoodItem(120, "OH MY Grill", "DHA Phase 6", "Smoky BBQ Brisket Burger", 1190, "Burgers", 4.8, 22, "12h Hickory Brisket", 870));
        menuList.addOrIncrement(new FoodItem(121, "Pompei Woodfire", "DHA Phase 6", "Woodfire Margherita & Basil Pizza", 1850, "Pizza", 4.8, 25, "450°C Brick Oven", 810));
        menuList.addOrIncrement(new FoodItem(122, "Movenpick Boutique", "DHA Phase 6", "Swiss Dark Chocolate Waffle", 890, "Desserts & Chai", 4.9, 15, "72% Swiss Couverture", 540));

        // Zone 4: Clifton
        menuList.addOrIncrement(new FoodItem(123, "Broadway Pizza", "Clifton", "13-Inch Phantom Crown Pizza", 1890, "Pizza", 4.7, 30, "Cream-Filled Crust", 1040));
        menuList.addOrIncrement(new FoodItem(124, "Broadway Pizza", "Clifton", "Stuffed Garlic Herb Breadsticks", 490, "Fast Food", 4.5, 18, "Roasted Garlic Butter", 440));
        menuList.addOrIncrement(new FoodItem(125, "Delizia Bakery", "Clifton", "Belgian Malt Chocolate Cake", 540, "Desserts & Chai", 4.9, 10, "Callebaut Ganache", 490));
        menuList.addOrIncrement(new FoodItem(126, "Delizia Bakery", "Clifton", "Lotus Biscoff Three Milk Cup", 620, "Desserts & Chai", 4.8, 10, "Caramelized Tres Leches", 520));
        menuList.addOrIncrement(new FoodItem(127, "BBQ Tonight", "Clifton", "Mutton Chops & Afghani Boti", 2150, "BBQ", 4.9, 35, "Royal Charcoal Grill", 880));
        menuList.addOrIncrement(new FoodItem(128, "Okra Bistro", "Clifton", "Herb Crusted Grilled Snapper", 2450, "Continental", 4.9, 32, "Lemon Caper Beurre", 580));
        menuList.addOrIncrement(new FoodItem(129, "Jade Garden", "Clifton", "Szechuan Crispy Duck & Noodles", 1780, "Chinese", 4.7, 28, "Five-Spice Glaze", 790));

        // Zone 5: PECHS
        menuList.addOrIncrement(new FoodItem(130, "Ginsoy Extreme Chinese", "PECHS", "Chicken Manchurian & Fried Rice", 1150, "Chinese", 4.8, 25, "Wok-Seared Classic", 760));
        menuList.addOrIncrement(new FoodItem(131, "Ginsoy Extreme Chinese", "PECHS", "Crispy Honey Chili Beef", 1390, "Chinese", 4.7, 25, "Caramelized Sesame", 810));
        menuList.addOrIncrement(new FoodItem(132, "Ginsoy Extreme Chinese", "PECHS", "Dragon Dynamite Prawns", 1520, "Chinese", 4.8, 28, "Tempura Sriracha Aioli", 670));
        menuList.addOrIncrement(new FoodItem(133, "Chai Shai", "PECHS", "Karak Matka Chai & Paratha", 390, "Desserts & Chai", 4.6, 15, "Cardamom Clay Pot", 420));
        menuList.addOrIncrement(new FoodItem(134, "Chai Shai", "PECHS", "Club Sandwich & Masala Fries", 640, "Fast Food", 4.6, 20, "Triple-Decker Toasted", 690));
        menuList.addOrIncrement(new FoodItem(135, "Javed Nihari", "PECHS", "Special Nalli Beef Nihari", 850, "Desi", 4.9, 25, "Overnight Bone Broth", 890));
        menuList.addOrIncrement(new FoodItem(136, "Aussie Burger Co.", "PECHS", "Meltdown Swiss Mushroom Burger", 960, "Burgers", 4.7, 20, "Sauteed Portobello", 780));

        // Zone 6: North Nazimabad
        menuList.addOrIncrement(new FoodItem(137, "California Pizza", "North Nazimabad", "14-Inch Fajita Sicilian Pizza", 1790, "Pizza", 4.7, 30, "Smoked Fajita & Olives", 970));
        menuList.addOrIncrement(new FoodItem(138, "California Pizza", "North Nazimabad", "Crunchy BBQ Chicken Wings", 750, "Fast Food", 4.6, 20, "Hickory Honey Glaze", 540));
        menuList.addOrIncrement(new FoodItem(139, "Kaybees", "North Nazimabad", "Special Chicken Shashlik Rice", 1050, "Chinese", 4.8, 25, "Tangy Bell Pepper Wok", 720));
        menuList.addOrIncrement(new FoodItem(140, "Kaybees", "North Nazimabad", "Hot Fudge Brownie Sundae", 590, "Desserts & Chai", 4.8, 12, "Warm Walnut Fudge", 610));
        menuList.addOrIncrement(new FoodItem(141, "Burger O'Clock", "North Nazimabad", "Crunchos Cheese Lava Burger", 890, "Burgers", 4.8, 22, "Molten Nacho Core", 850));
        menuList.addOrIncrement(new FoodItem(142, "Zameer Ansari BBQ", "North Nazimabad", "Malai Boti & Garlic Mayo Roll", 520, "BBQ", 4.8, 20, "Charcoal Seekh Wrap", 530));
        menuList.addOrIncrement(new FoodItem(143, "Cafe Praha", "North Nazimabad", "Creamy Fettuccine Mushroom Pasta", 1290, "Continental", 4.7, 25, "Roasted Garlic Cream", 760));
        menuList.addOrIncrement(new FoodItem(144, "Delhi Rabri House", "North Nazimabad", "Special Zafrani Rabri & Gulab Jamun", 450, "Desserts & Chai", 4.9, 10, "Saffron Reduced Milk", 550));

        // Pre-registered Guest Accounts
        customerTree.insert(new Customer(1001, "bilal", "1234", "Bilal Ahmed", "0300-1122334", "Korangi", "House 14-B, Sector 33-E", "Near Korangi No. 4 Market", 2));
        customerTree.insert(new Customer(1002, "sara", "1234", "Sara Khan", "0321-9988776", "Gulshan-e-Iqbal", "Flat 302, Al-Noor Heights, Block 13-D", "Opposite Bait-ul-Mukarram Masjid", 1));
        customerTree.insert(new Customer(1003, "usman", "1234", "Usman Tariq", "0333-4455667", "DHA Phase 6", "Bungalow 48-C, Khayaban-e-Rahat", "Near Bukhari Commercial Lane 4", 5));
    }

    // =========================================================================
    // CUSTOMER PORTAL SHELL (PURE CUSTOMER EXPERIENCE + VIP BADGE + SIGN OUT)
    // =========================================================================
    private BorderPane buildCustomerShell() {
        BorderPane shell = new BorderPane();
        shell.setStyle("-fx-background-color: " + WARM_IVORY_BG + ";");

        VBox sidebar = new VBox(12);
        sidebar.setPrefWidth(258);
        sidebar.setMinWidth(258);
        sidebar.setPadding(new Insets(22, 16, 20, 16));
        sidebar.setStyle("-fx-background-color: " + OBSIDIAN_BG + ";");

        Label brandLogo = new Label("BITESWIFT ROYALE");
        brandLogo.setTextFill(Color.web("#f59e0b"));
        brandLogo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));

        Label brandTag = new Label("GUEST DINING CONCIERGE");
        brandTag.setTextFill(Color.web("#a1a1aa"));
        brandTag.setFont(Font.font("Segoe UI", FontWeight.BOLD, 9.5));

        // Logged-in Profile Card with Loyalty Tier Crest
        VBox profileBox = new VBox(4);
        profileBox.setPadding(new Insets(11, 12, 11, 12));
        profileBox.setStyle("-fx-background-color: " + OBSIDIAN_CARD + "; -fx-background-radius: 10; -fx-border-color: #3f3f46; -fx-border-radius: 10;");
        sidebarUserNameLbl = new Label("Guest Diner");
        sidebarUserNameLbl.setTextFill(Color.web("#ffffff"));
        sidebarUserNameLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13.5));

        sidebarUserZoneLbl = new Label("📍 Karachi");
        sidebarUserZoneLbl.setTextFill(Color.web("#d4d4d8"));
        sidebarUserZoneLbl.setFont(Font.font("Segoe UI", 11));

        sidebarTierBadgeLbl = new Label("★ SILVER MEMBER (0 Orders)");
        sidebarTierBadgeLbl.setPadding(new Insets(3, 8, 3, 8));
        sidebarTierBadgeLbl.setStyle("-fx-background-color: rgba(200, 138, 43, 0.2); -fx-text-fill: #fbbf24; -fx-font-weight: bold; -fx-font-size: 9.5px; -fx-background-radius: 8;");
        profileBox.getChildren().addAll(sidebarUserNameLbl, sidebarUserZoneLbl, sidebarTierBadgeLbl);

        navUserBtn = createShadowNavButton("CURATED FOOD MENU");
        navTrackingBtn = createShadowNavButton("LIVE ORDER TRACKING (0)");

        navUserBtn.setOnAction(e -> switchCustomerTab(1));
        navTrackingBtn.setOnAction(e -> switchCustomerTab(2));

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        VBox promoCard = new VBox(5);
        promoCard.setPadding(new Insets(12));
        promoCard.setStyle("-fx-background-color: " + OBSIDIAN_CARD + "; -fx-background-radius: 10; -fx-border-color: #3f3f46; -fx-border-radius: 10;");
        Label promoTitle = new Label("PRIVILEGE VOUCHERS");
        promoTitle.setTextFill(Color.web("#fbbf24"));
        promoTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 10));
        Label promoList = new Label("• WELCOME15  (15% Off)\n• BITESWIFT100  (Rs. 100 Off)\n• FREEDEL  (Complimentary Delivery)");
        promoList.setTextFill(Color.web("#e4e4e7"));
        promoList.setFont(Font.font("Segoe UI", 11));
        promoCard.getChildren().addAll(promoTitle, promoList);

        Button btnLogout = createShadowNavButton("← SIGN OUT");
        btnLogout.setStyle("-fx-background-color: #27272a; -fx-text-fill: #fda4af; -fx-font-weight: bold; -fx-font-size: 11.5px; -fx-background-radius: 10; -fx-cursor: hand;");
        btnLogout.setOnAction(e -> logoutToLoginScreen());

        sidebar.getChildren().addAll(brandLogo, brandTag, profileBox, navUserBtn, navTrackingBtn, spacer, promoCard, btnLogout);
        shell.setLeft(sidebar);

        VBox rightArea = new VBox(0);
        rightArea.getChildren().add(buildCleanCustomerTopBar());

        userMenuView = buildUserMenuView();
        userTrackingView = buildOrderTrackingView();

        customerContentStack = new StackPane(userMenuView, userTrackingView);
        VBox.setVgrow(customerContentStack, Priority.ALWAYS);
        rightArea.getChildren().add(customerContentStack);

        shell.setCenter(rightArea);
        return shell;
    }

    private void switchCustomerTab(int tabIdx) {
        userMenuView.setVisible(tabIdx == 1);
        userTrackingView.setVisible(tabIdx == 2);

        String activeStyle = "-fx-background-color: " + CHAMPAGNE_GOLD + "; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-font-size: 11.5px; -fx-background-radius: 10; -fx-cursor: hand;";
        String inactiveStyle = "-fx-background-color: " + OBSIDIAN_CARD + "; -fx-text-fill: #e4e4e7; -fx-font-weight: bold; -fx-font-size: 11.5px; -fx-background-radius: 10; -fx-cursor: hand;";

        navUserBtn.setStyle(tabIdx == 1 ? activeStyle : inactiveStyle);
        navTrackingBtn.setStyle(tabIdx == 2 ? activeStyle : inactiveStyle);
    }

    // =========================================================================
    // ADMIN PORTAL SHELL (DEDICATED MANAGEMENT WORKSPACE + DEMO SIMULATOR)
    // =========================================================================
    private BorderPane buildAdminShell() {
        BorderPane shell = new BorderPane();
        shell.setStyle("-fx-background-color: " + WARM_IVORY_BG + ";");

        VBox sidebar = new VBox(12);
        sidebar.setPrefWidth(250);
        sidebar.setMinWidth(250);
        sidebar.setPadding(new Insets(22, 16, 20, 16));
        sidebar.setStyle("-fx-background-color: " + OBSIDIAN_BG + ";");

        Label brandLogo = new Label("BITESWIFT ROYALE");
        brandLogo.setTextFill(Color.web("#f59e0b"));
        brandLogo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));

        Label brandTag = new Label("EXECUTIVE ADMIN CONSOLE");
        brandTag.setTextFill(Color.web("#fda4af"));
        brandTag.setFont(Font.font("Segoe UI", FontWeight.BOLD, 9.5));

        VBox adminBadge = new VBox(3);
        adminBadge.setPadding(new Insets(10, 12, 10, 12));
        adminBadge.setStyle("-fx-background-color: " + OBSIDIAN_CARD + "; -fx-background-radius: 10; -fx-border-color: #c88a2b; -fx-border-radius: 10;");
        Label aName = new Label("Master Administrator");
        aName.setTextFill(Color.web("#ffffff"));
        aName.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        Label aRole = new Label("● Live Dispatch & Menu Access");
        aRole.setTextFill(Color.web("#34d399"));
        aRole.setFont(Font.font("Segoe UI", 11));
        adminBadge.getChildren().addAll(aName, aRole);

        Button btnSimulateOrders = createShadowNavButton("⚡ SIMULATE RUSH ORDERS");
        btnSimulateOrders.setStyle("-fx-background-color: #1e293b; -fx-text-fill: #38bdf8; -fx-font-weight: bold; -fx-font-size: 11px; -fx-background-radius: 10; -fx-cursor: hand;");
        btnSimulateOrders.setOnAction(e -> simulateIncomingRushOrders());

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button btnAdminLogout = createShadowNavButton("← SIGN OUT TO LOGIN");
        btnAdminLogout.setStyle("-fx-background-color: " + ROYAL_BURGUNDY + "; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-font-size: 11.5px; -fx-background-radius: 10; -fx-cursor: hand;");
        btnAdminLogout.setOnAction(e -> logoutToLoginScreen());

        sidebar.getChildren().addAll(brandLogo, brandTag, adminBadge, btnSimulateOrders, spacer, btnAdminLogout);
        shell.setLeft(sidebar);
        shell.setCenter(buildAdminPanel());
        return shell;
    }

    private void simulateIncomingRushOrders() {
        String[] r1 = deliveryGraph.computeShortestHubSequence("DHA Phase 6");
        Order o1 = new Order(nextOrderId++, 1003, "Usman Tariq", "0333-4455667",
                "DHA Phase 6", "Bungalow 48-C, Khayaban-e-Rahat", "Near Bukhari Commercial Lane 4",
                "1x Mutton Peshawari Karahi, 1x Chicken Malai Boti Platter", "Extra green chilies & mint chutney",
                "Hand directly to recipient", true, 3900, "Bank Card", true,
                deliveryGraph.computeEtaMinutes("DHA Phase 6", true), r1, deliveryGraph.computeShortestDistance("DHA Phase 6"));

        String[] r2 = deliveryGraph.computeShortestHubSequence("Gulshan-e-Iqbal");
        Order o2 = new Order(nextOrderId++, 1002, "Sara Khan", "0321-9988776",
                "Gulshan-e-Iqbal", "Flat 302, Al-Noor Heights, Block 13-D", "Opposite Bait-ul-Mukarram Masjid",
                "2x Firehouse Double Smash Burger", "Medium-well, extra cheese slice",
                "Leave at apartment reception", true, 1980, "EasyPaisa", false,
                deliveryGraph.computeEtaMinutes("Gulshan-e-Iqbal", false), r2, deliveryGraph.computeShortestDistance("Gulshan-e-Iqbal"));

        urgentHeap.insert(o1);
        standardQueue.enqueue(o2);
        historyStack.push(o1);
        historyStack.push(o2);
        totalRevenue += (o1.getTotalAmount() + o2.getTotalAmount());
        refreshAllUI();
        alert("Rush Orders Simulated!", "Added 1 Express Priority order (DHA Phase 6) and 1 Standard order (Gulshan-e-Iqbal) to the live dispatch queues.");
    }

    // =========================================================================
    // ELITE FINE-DINING DISH ARTWORK + RADIAL LIGHTING + CHEF BADGES
    // =========================================================================
    private StackPane createDishMediaBanner(FoodItem item) {
        StackPane banner = new StackPane();
        banner.setPrefSize(252, 130);
        banner.setMaxSize(252, 130);

        Canvas canvas = new Canvas(252, 130);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        String cat = item.getCategory().toLowerCase();
        Color c1, c2;
        if (cat.contains("burger")) {
            c1 = Color.web("#292524"); c2 = Color.web("#78350f");
        } else if (cat.contains("fast")) {
            c1 = Color.web("#27272a"); c2 = Color.web("#881337");
        } else if (cat.contains("bbq")) {
            c1 = Color.web("#1c1917"); c2 = Color.web("#9a3412");
        } else if (cat.contains("desi")) {
            c1 = Color.web("#292524"); c2 = Color.web("#854d0e");
        } else if (cat.contains("chinese")) {
            c1 = Color.web("#18181b"); c2 = Color.web("#9f1239");
        } else if (cat.contains("pizza")) {
            c1 = Color.web("#27272a"); c2 = Color.web("#b45309");
        } else if (cat.contains("continental")) {
            c1 = Color.web("#18181b"); c2 = Color.web("#065f46");
        } else {
            c1 = Color.web("#1e1b4b"); c2 = Color.web("#581c87");
        }

        gc.setFill(new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, c1), new Stop(1, c2)));
        gc.fillRect(0, 0, 252, 130);

        // Ambient Warm Radial Spotlight behind Plate
        gc.setFill(new RadialGradient(0, 0, 126, 65, 68, false, CycleMethod.NO_CYCLE,
                new Stop(0, Color.rgb(251, 191, 36, 0.35)), new Stop(1, Color.TRANSPARENT)));
        gc.fillOval(58, -3, 136, 136);

        // Gold-Rimmed Porcelain Plate
        gc.setFill(Color.web("#fafaf9"));
        gc.fillOval(74, 15, 104, 100);
        gc.setStroke(Color.web(CHAMPAGNE_GOLD));
        gc.setLineWidth(1.8);
        gc.strokeOval(79, 20, 94, 90);

        if (cat.contains("burger")) {
            gc.setFill(Color.web("#d97706"));
            gc.fillArc(88, 26, 76, 42, 0, 180, ArcType.ROUND);
            gc.setFill(Color.web("#fef3c7"));
            gc.fillOval(108, 33, 4, 2); gc.fillOval(122, 30, 4, 2); gc.fillOval(136, 34, 4, 2);
            gc.setFill(Color.web("#16a34a"));
            gc.fillRoundRect(84, 47, 84, 8, 6, 6);
            gc.setFill(Color.web("#facc15"));
            gc.fillPolygon(new double[]{88, 164, 126}, new double[]{54, 54, 68}, 3);
            gc.setFill(Color.web("#78350f"));
            gc.fillRoundRect(87, 55, 78, 12, 10, 10);
            gc.setFill(Color.web("#451a03"));
            gc.fillRoundRect(88, 67, 76, 11, 8, 8);
            gc.setFill(Color.web("#b45309"));
            gc.fillRoundRect(90, 78, 72, 13, 8, 8);
        } else if (cat.contains("fast")) {
            gc.setFill(Color.web("#dc2626"));
            gc.fillPolygon(new double[]{98, 154, 148, 104}, new double[]{50, 50, 96, 96}, 4);
            gc.setFill(Color.web("#facc15"));
            gc.fillRoundRect(102, 28, 7, 28, 3, 3);
            gc.fillRoundRect(112, 24, 7, 32, 3, 3);
            gc.fillRoundRect(122, 22, 7, 34, 3, 3);
            gc.fillRoundRect(132, 26, 7, 30, 3, 3);
            gc.fillRoundRect(141, 31, 7, 25, 3, 3);
        } else if (cat.contains("bbq")) {
            gc.setStroke(Color.web("#78350f"));
            gc.setLineWidth(3);
            gc.strokeLine(80, 88, 172, 34);
            gc.strokeLine(84, 98, 176, 44);
            gc.setFill(Color.web("#b91c1c"));
            gc.fillRoundRect(100, 60, 18, 14, 6, 6);
            gc.fillRoundRect(122, 48, 18, 14, 6, 6);
            gc.fillRoundRect(144, 36, 18, 14, 6, 6);
            gc.setFill(Color.web("#16a34a"));
            gc.fillOval(116, 78, 14, 8);
        } else if (cat.contains("pizza")) {
            gc.setFill(Color.web("#d97706"));
            gc.fillArc(82, 22, 88, 88, 45, 90, ArcType.ROUND);
            gc.setFill(Color.web("#fde047"));
            gc.fillPolygon(new double[]{126, 96, 156}, new double[]{100, 40, 40}, 3);
            gc.setFill(Color.web("#dc2626"));
            gc.fillOval(116, 48, 11, 11);
            gc.fillOval(132, 56, 10, 10);
            gc.fillOval(121, 70, 9, 9);
        } else if (cat.contains("chinese")) {
            gc.setFill(Color.web("#be123c"));
            gc.fillArc(88, 44, 76, 62, 180, 180, ArcType.CHORD);
            gc.setStroke(Color.web("#f59e0b"));
            gc.setLineWidth(2.5);
            gc.strokeArc(96, 60, 58, 14, 180, 180, ArcType.OPEN);
            gc.setStroke(Color.web("#78350f"));
            gc.strokeLine(86, 34, 168, 56);
            gc.strokeLine(86, 44, 168, 50);
        } else if (cat.contains("continental")) {
            gc.setFill(Color.web("#78350f"));
            gc.fillRoundRect(90, 46, 72, 42, 18, 18);
            gc.setStroke(Color.web("#451a03"));
            gc.setLineWidth(2);
            gc.strokeLine(102, 52, 112, 82);
            gc.strokeLine(120, 52, 130, 82);
            gc.strokeLine(138, 52, 148, 82);
            gc.setFill(Color.web("#16a34a"));
            gc.fillOval(133, 40, 16, 10);
        } else if (cat.contains("dessert") || cat.contains("chai")) {
            gc.setFill(Color.web("#451a03"));
            gc.fillPolygon(new double[]{92, 160, 160, 92}, new double[]{50, 36, 88, 88}, 4);
            gc.setFill(Color.web("#f472b6"));
            gc.fillRect(92, 62, 68, 6);
            gc.setFill(Color.web("#e11d48"));
            gc.fillOval(122, 24, 13, 13);
        } else {
            gc.setFill(Color.web("#9a3412"));
            gc.fillArc(86, 42, 80, 64, 180, 180, ArcType.CHORD);
            gc.setFill(Color.web("#f59e0b"));
            gc.fillArc(90, 52, 72, 34, 0, 180, ArcType.CHORD);
            gc.setFill(Color.web("#dc2626"));
            gc.fillOval(114, 58, 8, 8);
            gc.fillOval(128, 60, 7, 7);
            gc.setFill(Color.web("#16a34a"));
            gc.fillOval(122, 53, 10, 5);
        }

        banner.getChildren().add(canvas);

        CheckBox selectChk = new CheckBox("Select");
        selectChk.setSelected(item.isMultiSelected());
        selectChk.setStyle("-fx-background-color: rgba(255,255,255,0.95); -fx-text-fill: #18181b; -fx-font-weight: bold; -fx-font-size: 10px; -fx-padding: 2 7; -fx-background-radius: 10; -fx-cursor: hand;");
        selectChk.setOnAction(e -> {
            item.setMultiSelected(selectChk.isSelected());
            updateMultiSelectBadge();
        });
        StackPane.setAlignment(selectChk, Pos.TOP_LEFT);
        StackPane.setMargin(selectChk, new Insets(8, 0, 0, 8));

        Label ratingPill = new Label("★ " + item.getRating() + " • " + item.getPrepTimeMins() + "m");
        ratingPill.setPadding(new Insets(2, 8, 2, 8));
        ratingPill.setStyle("-fx-background-color: #18181b; -fx-text-fill: #fbbf24; -fx-font-weight: bold; -fx-font-size: 10px; -fx-background-radius: 10; -fx-border-color: #c88a2b; -fx-border-radius: 10;");
        StackPane.setAlignment(ratingPill, Pos.TOP_RIGHT);
        StackPane.setMargin(ratingPill, new Insets(8, 8, 0, 0));

        Label zonePill = new Label("📍 " + item.getServiceArea());
        zonePill.setPadding(new Insets(2, 8, 2, 8));
        zonePill.setStyle("-fx-background-color: rgba(24, 24, 27, 0.90); -fx-text-fill: #fafaf9; -fx-font-weight: bold; -fx-font-size: 10px; -fx-background-radius: 8;");
        StackPane.setAlignment(zonePill, Pos.BOTTOM_LEFT);
        StackPane.setMargin(zonePill, new Insets(0, 0, 8, 8));

        Button favBtn = new Button(item.isFavorite() ? "♥" : "♡");
        favBtn.setStyle(item.isFavorite()
                ? "-fx-background-color: #ffffff; -fx-text-fill: #be123c; -fx-font-weight: bold; -fx-font-size: 12px; -fx-background-radius: 20; -fx-padding: 1 7; -fx-cursor: hand;"
                : "-fx-background-color: rgba(255,255,255,0.92); -fx-text-fill: #52525b; -fx-font-weight: bold; -fx-font-size: 12px; -fx-background-radius: 20; -fx-padding: 1 7; -fx-cursor: hand;");
        favBtn.setOnAction(e -> {
            item.toggleFavorite();
            applyAllFilters();
        });
        StackPane.setAlignment(favBtn, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(favBtn, new Insets(0, 8, 8, 0));

        banner.getChildren().addAll(selectChk, ratingPill, zonePill, favBtn);
        return banner;
    }

    private Button createShadowNavButton(String text) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setPadding(new Insets(12, 14, 12, 14));
        btn.setEffect(createDropShadow(8, 0.35));
        return btn;
    }

    // =========================================================================
    // ELITE CONSUMER TOP HEADER BAR
    // =========================================================================
    private HBox buildCleanCustomerTopBar() {
        HBox bar = new HBox(12);
        bar.setPadding(new Insets(12, 22, 12, 22));
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e4e4e7; -fx-border-width: 0 0 1 0;");

        VBox greetingCol = new VBox(2);
        welcomeHeaderLbl = new Label("Signature Dining, Delivered to Your Doorstep");
        welcomeHeaderLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        welcomeHeaderLbl.setTextFill(Color.web(DEEP_CHARCOAL));

        Label subLbl = new Label("Select multiple dishes together or customize individual chef specials in your dining bag");
        subLbl.setFont(Font.font("Segoe UI", 11));
        subLbl.setTextFill(Color.web("#71717a"));
        greetingCol.getChildren().addAll(welcomeHeaderLbl, subLbl);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        headerBatchAddBtn = createShadowButton("✓ Add Selected (0)", DEEP_CHARCOAL);
        headerBatchAddBtn.setVisible(false);
        headerBatchAddBtn.setManaged(false);
        headerBatchAddBtn.setOnAction(e -> {
            int added = 0;
            CustomLinkedList.Node curr = menuList.getHead();
            while (curr != null) {
                if (curr.data.isMultiSelected()) {
                    cartList.addOrIncrement(curr.data);
                    curr.data.setMultiSelected(false);
                    added++;
                }
                curr = curr.next;
            }
            if (added > 0) {
                updateMultiSelectBadge();
                applyAllFilters();
                updateCartVisibilityAndTotals();
            }
        });

        activeZoneHeaderLbl = new Label("📍 All Karachi Zones");
        activeZoneHeaderLbl.setPadding(new Insets(7, 14, 7, 14));
        activeZoneHeaderLbl.setStyle("-fx-background-color: #f4f4f5; -fx-text-fill: #27272a; -fx-font-weight: bold; -fx-font-size: 12px; -fx-background-radius: 20;");

        headerCartBtn = new Button("🛍 Bag: 0 Items");
        headerCartBtn.setPadding(new Insets(8, 18, 8, 18));
        headerCartBtn.setStyle("-fx-background-color: #fef3c7; -fx-text-fill: #92400e; -fx-font-weight: bold; -fx-font-size: 12px; -fx-background-radius: 20; -fx-border-color: #f59e0b; -fx-border-radius: 20; -fx-cursor: hand;");
        headerCartBtn.setOnAction(e -> {
            if (cartList.size() == 0) {
                alert("Your Dining Bag is Empty", "Tick multiple items or click '+ Add to Bag' on any dish to begin!");
            } else {
                boolean currentlyShown = cartDrawerPanel.isVisible();
                cartDrawerPanel.setVisible(!currentlyShown);
                cartDrawerPanel.setManaged(!currentlyShown);
            }
        });

        bar.getChildren().addAll(greetingCol, spacer, headerBatchAddBtn, activeZoneHeaderLbl, headerCartBtn);
        return bar;
    }

    private void updateMultiSelectBadge() {
        int selCount = 0;
        CustomLinkedList.Node curr = menuList.getHead();
        while (curr != null) {
            if (curr.data.isMultiSelected()) selCount++;
            curr = curr.next;
        }
        if (selCount > 0) {
            headerBatchAddBtn.setText("✓ Add Selected (" + selCount + ") to Bag");
            headerBatchAddBtn.setVisible(true);
            headerBatchAddBtn.setManaged(true);
        } else {
            headerBatchAddBtn.setVisible(false);
            headerBatchAddBtn.setManaged(false);
        }
    }

    // =========================================================================
    // VIEW 1: CURATED MENU GRID + CHEF CUSTOMIZATION + LOCATION & PAYMENTS
    // =========================================================================
    private VBox buildUserMenuView() {
        VBox wrapper = new VBox(10);
        wrapper.setPadding(new Insets(12, 18, 14, 18));

        HBox mainBody = new HBox(16);
        VBox.setVgrow(mainBody, Priority.ALWAYS);

        VBox leftWorkspace = new VBox(10);
        HBox.setHgrow(leftWorkspace, Priority.ALWAYS);

        VBox discoveryCard = createElevatedCard();
        discoveryCard.setPadding(new Insets(10, 14, 10, 14));

        HBox filterBar = new HBox(8);
        filterBar.setAlignment(Pos.CENTER_LEFT);

        userAreaFilterCombo = new ComboBox<>();
        userAreaFilterCombo.getItems().add("All Areas");
        userAreaFilterCombo.getItems().addAll(deliveryGraph.getDeliveryAreas());
        userAreaFilterCombo.setValue("All Areas");
        userAreaFilterCombo.setPrefWidth(150);
        userAreaFilterCombo.setStyle("-fx-font-weight: bold; -fx-background-radius: 8;");

        restaurantFilterCombo = new ComboBox<>();
        restaurantFilterCombo.setPrefWidth(195);
        restaurantFilterCombo.setStyle("-fx-font-weight: bold; -fx-background-radius: 8;");

        searchInput = new TextField();
        searchInput.setPromptText("Search dish or restaurant...");
        searchInput.setPrefWidth(175);
        searchInput.setStyle("-fx-background-radius: 8; -fx-padding: 5 10;");

        Button btnSearch = createShadowButton("Search", DEEP_CHARCOAL);
        Button btnLowHigh = createShadowButton("Price ↑", "#3f3f46");
        Button btnHighLow = createShadowButton("Price ↓", "#3f3f46");
        Button btnTopRated = createShadowButton("Top ★", CHAMPAGNE_GOLD);
        Button btnReset = createShadowButton("Reset", "#71717a");

        filterBar.getChildren().addAll(userAreaFilterCombo, restaurantFilterCombo,
                searchInput, btnSearch, btnLowHigh, btnHighLow, btnTopRated, btnReset);

        categoryButtonsRow = new HBox(7);
        categoryButtonsRow.setAlignment(Pos.CENTER_LEFT);
        String[] categories = {"All", "Burgers", "Fast Food", "BBQ", "Desi", "Chinese", "Pizza", "Continental", "Desserts & Chai", "♥ Favorites"};
        for (String cat : categories) {
            Button catBtn = new Button(cat);
            catBtn.setUserData(cat);
            catBtn.setOnAction(e -> {
                selectedCategory = cat;
                updateCategoryButtonStyles();
                applyAllFilters();
            });
            categoryButtonsRow.getChildren().add(catBtn);
        }
        updateCategoryButtonStyles();

        discoveryCard.getChildren().addAll(filterBar, categoryButtonsRow);

        menuCardsGrid = new FlowPane();
        menuCardsGrid.setHgap(15);
        menuCardsGrid.setVgap(15);
        menuCardsGrid.setPadding(new Insets(4));

        ScrollPane menuScrollPane = new ScrollPane(menuCardsGrid);
        menuScrollPane.setFitToWidth(true);
        menuScrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent; -fx-border-color: transparent;");
        VBox.setVgrow(menuScrollPane, Priority.ALWAYS);

        leftWorkspace.getChildren().addAll(discoveryCard, menuScrollPane);

        // RIGHT DRAWER: LUXURY CHECKOUT (CHEF NOTES + CUTLERY + DROP-OFF + PAYMENTS)
        cartDrawerPanel = createElevatedCard();
        cartDrawerPanel.setPrefWidth(385);
        cartDrawerPanel.setMinWidth(385);
        cartDrawerPanel.setPadding(new Insets(12, 14, 12, 14));
        cartDrawerPanel.setVisible(false);
        cartDrawerPanel.setManaged(false);

        ScrollPane rightCartOuterScroll = new ScrollPane();
        rightCartOuterScroll.setFitToWidth(true);
        rightCartOuterScroll.setStyle("-fx-background-color: transparent; -fx-background: transparent; -fx-border-color: transparent;");
        VBox.setVgrow(rightCartOuterScroll, Priority.ALWAYS);

        VBox cartContentStack = new VBox(8);

        HBox cartHeaderRow = new HBox();
        cartHeaderRow.setAlignment(Pos.CENTER_LEFT);
        Label lblCartTitle = new Label("Your Dining Bag");
        lblCartTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        lblCartTitle.setTextFill(Color.web(DEEP_CHARCOAL));

        Region cartSpacer = new Region();
        HBox.setHgrow(cartSpacer, Priority.ALWAYS);

        Button btnClearCart = createShadowButton("Clear", "#71717a");
        cartHeaderRow.getChildren().addAll(lblCartTitle, cartSpacer, btnClearCart);

        cartItemsContainer = new VBox(6);
        ScrollPane cartItemsScroll = new ScrollPane(cartItemsContainer);
        cartItemsScroll.setFitToWidth(true);
        cartItemsScroll.setPrefHeight(115);
        cartItemsScroll.setStyle("-fx-background-color: #fafaf9; -fx-background: #fafaf9; -fx-border-color: #e4e4e7; -fx-border-radius: 8;");

        // Chef's Special Note & Eco Cutlery
        txtChefNotes = new TextField();
        txtChefNotes.setPromptText("Chef's Special Note (e.g. Extra spicy, less oil)");

        HBox diningPrefsRow = new HBox(8);
        diningPrefsRow.setAlignment(Pos.CENTER_LEFT);
        CheckBox chkCutlery = new CheckBox("Include Eco Cutlery");
        chkCutlery.setSelected(true);
        chkCutlery.setStyle("-fx-font-size: 11px; -fx-font-weight: bold;");

        ComboBox<String> dropoffStyleCombo = new ComboBox<>();
        dropoffStyleCombo.getItems().addAll("Hand to me directly", "Leave at gate / reception");
        dropoffStyleCombo.setValue("Hand to me directly");
        dropoffStyleCombo.setStyle("-fx-font-size: 10.5px;");
        HBox.setHgrow(dropoffStyleCombo, Priority.ALWAYS);
        diningPrefsRow.getChildren().addAll(chkCutlery, dropoffStyleCombo);

        HBox promoRow = new HBox(6);
        TextField txtPromo = new TextField();
        txtPromo.setPromptText("Voucher code (WELCOME15)");
        HBox.setHgrow(txtPromo, Priority.ALWAYS);
        Button btnApplyPromo = createShadowButton("Apply", DEEP_CHARCOAL);
        promoRow.getChildren().addAll(txtPromo, btnApplyPromo);

        VBox billBox = new VBox(3);
        billBox.setPadding(new Insets(8, 10, 8, 10));
        billBox.setStyle("-fx-background-color: #fffbeb; -fx-background-radius: 8; -fx-border-color: #fcd34d; -fx-border-radius: 8;");

        cartSubtotalLabel = new Label("Subtotal: Rs. 0");
        cartSubtotalLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        cartDiscountLabel = new Label("Voucher Discount: - Rs. 0");
        cartDiscountLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        cartDiscountLabel.setTextFill(Color.web(EMERALD_GREEN));
        cartDeliveryFeeLabel = new Label("Delivery Fee: Rs. 100");
        cartDeliveryFeeLabel.setFont(Font.font("Segoe UI", 11));
        cartGrandTotalLabel = new Label("Total Payable: Rs. 0");
        cartGrandTotalLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        cartGrandTotalLabel.setTextFill(Color.web("#b45309"));
        billBox.getChildren().addAll(cartSubtotalLabel, cartDiscountLabel, cartDeliveryFeeLabel, new Separator(), cartGrandTotalLabel);

        Label lblCust = new Label("Delivery Location & Famous Landmark");
        lblCust.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        lblCust.setTextFill(Color.web(DEEP_CHARCOAL));

        txtCustName = new TextField();
        txtCustName.setPromptText("Recipient Full Name");

        txtCustPhone = new TextField();
        txtCustPhone.setPromptText("Mobile Number");

        checkoutAreaCombo = new ComboBox<>();
        checkoutAreaCombo.getItems().addAll(deliveryGraph.getDeliveryAreas());
        checkoutAreaCombo.setValue("Korangi");
        checkoutAreaCombo.setMaxWidth(Double.MAX_VALUE);

        txtFullAddress = new TextField();
        txtFullAddress.setPromptText("Complete Address (House/Flat #, Street, Block)");

        txtFamousLandmark = new TextField();
        txtFamousLandmark.setPromptText("Famous Place / Landmark Near House");

        Label lblPay = new Label("Payment Method");
        lblPay.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        lblPay.setTextFill(Color.web(DEEP_CHARCOAL));

        ComboBox<String> paymentMethodCombo = new ComboBox<>();
        paymentMethodCombo.getItems().addAll(
            "Cash on Delivery (COD)",
            "EasyPaisa Mobile Account",
            "JazzCash Mobile Wallet",
            "Debit / Credit Bank Card"
        );
        paymentMethodCombo.setValue("Cash on Delivery (COD)");
        paymentMethodCombo.setMaxWidth(Double.MAX_VALUE);
        paymentMethodCombo.setStyle("-fx-font-weight: bold;");

        TextField txtPaymentDetails = new TextField();
        txtPaymentDetails.setPromptText("Pay cash to rider upon arrival");
        txtPaymentDetails.setDisable(true);

        paymentMethodCombo.setOnAction(e -> {
            String pm = paymentMethodCombo.getValue();
            if (pm.startsWith("Cash")) {
                txtPaymentDetails.clear();
                txtPaymentDetails.setPromptText("Pay cash to rider upon arrival");
                txtPaymentDetails.setDisable(true);
            } else if (pm.startsWith("EasyPaisa")) {
                txtPaymentDetails.setDisable(false);
                txtPaymentDetails.setPromptText("Enter 11-digit EasyPaisa Mobile Number");
            } else if (pm.startsWith("JazzCash")) {
                txtPaymentDetails.setDisable(false);
                txtPaymentDetails.setPromptText("Enter 11-digit JazzCash Mobile Number");
            } else {
                txtPaymentDetails.setDisable(false);
                txtPaymentDetails.setPromptText("Enter 16-digit Card Number");
            }
        });

        CheckBox chkUrgent = new CheckBox("Express Priority Delivery (15-20 mins)");
        chkUrgent.setStyle("-fx-text-fill: " + ROYAL_BURGUNDY + "; -fx-font-weight: bold;");

        Button btnCheckout = createShadowButton("CONFIRM & PLACE ORDER", EMERALD_GREEN);
        btnCheckout.setMaxWidth(Double.MAX_VALUE);
        btnCheckout.setPadding(new Insets(12));
        btnCheckout.setStyle("-fx-background-color: " + EMERALD_GREEN + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px; -fx-background-radius: 10; -fx-cursor: hand;");

        cartContentStack.getChildren().addAll(cartHeaderRow, cartItemsScroll, txtChefNotes, diningPrefsRow,
                promoRow, billBox, lblCust, txtCustName, txtCustPhone, checkoutAreaCombo, txtFullAddress, txtFamousLandmark,
                lblPay, paymentMethodCombo, txtPaymentDetails, chkUrgent, btnCheckout);

        rightCartOuterScroll.setContent(cartContentStack);
        cartDrawerPanel.getChildren().add(rightCartOuterScroll);

        mainBody.getChildren().addAll(leftWorkspace, cartDrawerPanel);
        wrapper.getChildren().add(mainBody);

        userAreaFilterCombo.setOnAction(e -> {
            String areaVal = userAreaFilterCombo.getValue();
            if (areaVal != null && !areaVal.equals("All Areas")) {
                checkoutAreaCombo.setValue(areaVal);
                activeZoneHeaderLbl.setText("📍 Delivering to: " + areaVal);
            } else if (loggedInCustomer != null) {
                activeZoneHeaderLbl.setText("📍 " + loggedInCustomer.getArea());
            } else {
                activeZoneHeaderLbl.setText("📍 All Karachi Zones");
            }
            refreshRestaurantFilterDropdown(areaVal);
            applyAllFilters();
        });
        restaurantFilterCombo.setOnAction(e -> applyAllFilters());
        btnSearch.setOnAction(e -> applyAllFilters());

        btnLowHigh.setOnAction(e -> sortAndRenderGrid(true, false));
        btnHighLow.setOnAction(e -> sortAndRenderGrid(false, false));
        btnTopRated.setOnAction(e -> sortAndRenderGrid(false, true));
        btnReset.setOnAction(e -> {
            searchInput.clear();
            selectedCategory = "All";
            updateCategoryButtonStyles();
            userAreaFilterCombo.setValue("All Areas");
            refreshRestaurantFilterDropdown("All Areas");
            applyAllFilters();
        });

        btnApplyPromo.setOnAction(e -> {
            String code = txtPromo.getText().trim().toUpperCase();
            if (code.equals("WELCOME15") || code.equals("BITESWIFT100") || code.equals("FREEDEL")) {
                appliedPromoCode = code;
                updateCartVisibilityAndTotals();
                alert("Voucher Applied!", "Privilege code '" + code + "' applied to your order!");
            } else {
                alert("Invalid Voucher", "Try WELCOME15, BITESWIFT100, or FREEDEL.");
            }
        });

        btnClearCart.setOnAction(e -> {
            cartList.clear();
            appliedPromoCode = "";
            txtPromo.clear();
            txtChefNotes.clear();
            updateCartVisibilityAndTotals();
        });

        btnCheckout.setOnAction(e -> {
            if (cartList.size() == 0) return;

            String name = txtCustName.getText().trim();
            String phone = txtCustPhone.getText().trim();
            String area = checkoutAreaCombo.getValue();
            String fullAddr = txtFullAddress.getText().trim();
            String landmark = txtFamousLandmark.getText().trim();
            String chefNote = txtChefNotes.getText().trim();
            String dropoff = dropoffStyleCombo.getValue();
            boolean cutlery = chkCutlery.isSelected();
            String payMethod = paymentMethodCombo.getValue();
            String payRef = txtPaymentDetails.getText().trim();

            if (name.isEmpty() || phone.isEmpty() || fullAddr.isEmpty() || landmark.isEmpty()) {
                alert("Complete Location Required", "Please confirm your Name, Phone, Street Address, and Famous Landmark near your house.");
                return;
            }
            if (!payMethod.startsWith("Cash") && payRef.isEmpty()) {
                alert("Payment Details Required", "Please enter your account or card number for " + payMethod + ".");
                return;
            }

            int assignedCustId = (loggedInCustomer != null) ? loggedInCustomer.getId() : nextCustomerId++;
            if (loggedInCustomer != null) {
                loggedInCustomer.updateOrderDetails(area, fullAddr, landmark);
                populateCustomerSessionUI(loggedInCustomer);
            }

            double subtotal = calculateCartSubtotal();
            double discount = calculatePromoDiscount(subtotal);
            double delivery = appliedPromoCode.equals("FREEDEL") ? 0 : 100;
            double grandTotal = Math.max(0, subtotal - discount + delivery);

            StringBuilder items = new StringBuilder();
            CustomLinkedList.Node curr = cartList.getHead();
            while (curr != null) {
                items.append(curr.quantity).append("x ").append(curr.data.getName());
                if (curr.next != null) items.append(", ");
                curr = curr.next;
            }

            boolean isUrgent = chkUrgent.isSelected();
            int etaMins = deliveryGraph.computeEtaMinutes(area, isUrgent);
            String[] routeHubs = deliveryGraph.computeShortestHubSequence(area);
            int distKm = deliveryGraph.computeShortestDistance(area);
            String shortPayLabel = payMethod.startsWith("Cash") ? "COD" :
                                   payMethod.startsWith("EasyPaisa") ? "EasyPaisa" :
                                   payMethod.startsWith("JazzCash") ? "JazzCash" : "Bank Card";

            Order placed = new Order(nextOrderId++, assignedCustId, name, phone, area, fullAddr, landmark,
                    items.toString(), chefNote, dropoff, cutlery, grandTotal, shortPayLabel, isUrgent,
                    etaMins, routeHubs, distKm);

            if (isUrgent) urgentHeap.insert(placed);
            else standardQueue.enqueue(placed);

            historyStack.push(placed);
            totalRevenue += grandTotal;
            cartList.clear();
            appliedPromoCode = "";
            txtPromo.clear();
            txtChefNotes.clear();

            refreshAllUI();
            switchCustomerTab(2);
            alert("Order Confirmed!", "Order #" + placed.getOrderId() + " is confirmed!\n" +
                    "Estimated Arrival: ~" + placed.getEtaMinutes() + " mins\n" +
                    "Assigned Rider: " + placed.getRiderName() + " (★ " + placed.getRiderRating() + " • " + placed.getRiderPhone() + ")\n" +
                    "Delivering to: " + fullAddr + " (Near " + landmark + ")");
        });

        return wrapper;
    }

    // =========================================================================
    // VIEW 2: ELITE LIVE ORDER TRACKING + VISUAL GPS ROUTE RADAR + CLIPBOARD
    // =========================================================================
    private VBox buildOrderTrackingView() {
        VBox wrapper = new VBox(12);
        wrapper.setPadding(new Insets(16, 22, 18, 22));

        HBox topRow = new HBox(10);
        topRow.setAlignment(Pos.CENTER_LEFT);
        Label titleLbl = new Label("Live Order Concierge & GPS Rider Radar");
        titleLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 19));
        titleLbl.setTextFill(Color.web(DEEP_CHARCOAL));

        Region sp = new Region();
        HBox.setHgrow(sp, Priority.ALWAYS);

        Button btnCopyStatus = createShadowButton("📋 Copy Rider & ETA Info", CHAMPAGNE_GOLD);
        Button btnBackMenu = createShadowButton("← Back to Menu", DEEP_CHARCOAL);
        Button btnUndoLast = createShadowButton("Cancel Recent Order", ROYAL_BURGUNDY);
        topRow.getChildren().addAll(titleLbl, sp, btnCopyStatus, btnBackMenu, btnUndoLast);

        // ELITE LIVE TRACKER CARD
        VBox trackerCard = createElevatedCard();
        trackerCard.setPadding(new Insets(14));

        HBox stepsRow = new HBox(10);
        stepsRow.setAlignment(Pos.CENTER);
        step1Lbl = createStepPill("1. Order Confirmed");
        step2Lbl = createStepPill("2. Chef Preparing");
        step3Lbl = createStepPill("3. Rider On The Way");
        step4Lbl = createStepPill("4. Delivered");
        stepsRow.getChildren().addAll(step1Lbl, step2Lbl, step3Lbl, step4Lbl);

        HBox riderAndEtaBanner = new HBox(16);
        riderAndEtaBanner.setPadding(new Insets(11, 16, 11, 16));
        riderAndEtaBanner.setAlignment(Pos.CENTER_LEFT);
        riderAndEtaBanner.setStyle("-fx-background-color: #fafaf9; -fx-background-radius: 10; -fx-border-color: #e4e4e7; -fx-border-radius: 10;");

        VBox riderCol = new VBox(3);
        trackRiderNameLbl = new Label("Assigned Rider: Waiting for your order...");
        trackRiderNameLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        trackRiderNameLbl.setTextFill(Color.web(DEEP_CHARCOAL));

        trackRiderMetaLbl = new Label("Rider Phone, Rating & Vehicle Details will appear here once you place an order.");
        trackRiderMetaLbl.setFont(Font.font("Segoe UI", 12));
        trackRiderMetaLbl.setTextFill(Color.web("#52525b"));

        trackAddressMetaLbl = new Label("Delivery Location & Famous Landmark near house will show here.");
        trackAddressMetaLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11.5));
        trackAddressMetaLbl.setTextFill(Color.web("#b45309"));
        riderCol.getChildren().addAll(trackRiderNameLbl, trackRiderMetaLbl, trackAddressMetaLbl);

        Region riderSp = new Region();
        HBox.setHgrow(riderSp, Priority.ALWAYS);

        trackEtaBadgeLbl = new Label("ETA: -- mins");
        trackEtaBadgeLbl.setPadding(new Insets(10, 18, 10, 18));
        trackEtaBadgeLbl.setStyle("-fx-background-color: " + DEEP_CHARCOAL + "; -fx-text-fill: #fbbf24; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 12;");

        riderAndEtaBanner.getChildren().addAll(riderCol, riderSp, trackEtaBadgeLbl);

        // VISUAL GPS ROUTE RADAR CANVAS
        gpsRadarCanvas = new Canvas(1020, 86);
        drawGpsRadar(null);

        trackerCard.getChildren().addAll(stepsRow, riderAndEtaBanner, gpsRadarCanvas);

        VBox listCard = createElevatedCard();
        VBox.setVgrow(listCard, Priority.ALWAYS);
        Label subLbl = new Label("Your Orders (Click any order to inspect live Rider GPS Radar & Chef Preferences):");
        subLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        subLbl.setTextFill(Color.web("#52525b"));

        userHistoryListView = new ListView<>();
        userHistoryListView.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 12px;");
        userHistoryListView.setPlaceholder(new Label("No orders placed on this account yet. Explore the Curated Food Menu to order!"));
        VBox.setVgrow(userHistoryListView, Priority.ALWAYS);

        trackingRouteInspector = new TextArea();
        trackingRouteInspector.setEditable(false);
        trackingRouteInspector.setPrefHeight(75);
        trackingRouteInspector.setPromptText("Full delivery route, chef notes, cutlery & order summary...");
        trackingRouteInspector.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 12px;");

        listCard.getChildren().addAll(subLbl, userHistoryListView, trackingRouteInspector);
        wrapper.getChildren().addAll(topRow, trackerCard, listCard);

        btnBackMenu.setOnAction(e -> switchCustomerTab(1));

        btnCopyStatus.setOnAction(e -> {
            if (activeTrackedOrder == null) {
                alert("No Active Order", "Place or select an order first to copy its tracking summary.");
                return;
            }
            String clipText = "BiteSwift Royale Order #" + activeTrackedOrder.getOrderId() +
                    " | Status: " + activeTrackedOrder.getStatus() +
                    " | ETA: ~" + activeTrackedOrder.getEtaMinutes() + " mins" +
                    " | Rider: " + activeTrackedOrder.getRiderName() + " (" + activeTrackedOrder.getRiderPhone() + ")" +
                    " | Drop-off: " + activeTrackedOrder.getFullAddress() + " (Near " + activeTrackedOrder.getFamousLandmark() + ")";
            ClipboardContent content = new ClipboardContent();
            content.putString(clipText);
            Clipboard.getSystemClipboard().setContent(content);
            alert("Copied to Clipboard", "Live order & rider details copied!");
        });

        userHistoryListView.setOnMouseClicked(e -> {
            Order selected = userHistoryListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                updateLiveTrackingSteps(selected);
            }
        });

        btnUndoLast.setOnAction(e -> {
            Order popped = historyStack.pop();
            if (popped == null) {
                alert("Empty History", "No recent orders to cancel.");
            } else {
                popped.setStatus("Cancelled");
                trackingRouteInspector.setText("CANCELLED: " + popped.toString());
                refreshAllUI();
                alert("Order Cancelled", "Order #" + popped.getOrderId() + " has been cancelled.");
            }
        });

        return wrapper;
    }

    private void drawGpsRadar(Order order) {
        GraphicsContext gc = gpsRadarCanvas.getGraphicsContext2D();
        double w = gpsRadarCanvas.getWidth();
        double h = gpsRadarCanvas.getHeight();

        gc.setFill(Color.web("#18181b"));
        gc.fillRoundRect(0, 0, w, h, 10, 10);
        gc.setStroke(Color.web("#3f3f46"));
        gc.setLineWidth(1);
        gc.strokeRoundRect(0.5, 0.5, w - 1, h - 1, 10, 10);

        if (order == null) {
            gc.setFill(Color.web("#a1a1aa"));
            gc.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
            gc.fillText("LIVE GPS ROUTE TELEMETRY — Place an order to visualize checkpoint hops from Central Kitchen Hub to your doorstep", 24, 47);
            return;
        }

        String[] hubs = order.getRouteHubs();
        int count = hubs.length;
        double startX = 95;
        double endX = w - 140;
        double y = 38;

        // Draw connecting glowing gold highway line
        gc.setStroke(Color.web(CHAMPAGNE_GOLD));
        gc.setLineWidth(3.5);
        gc.strokeLine(startX, y, endX, y);

        double stepX = (count > 1) ? (endX - startX) / (count - 1) : 0;
        for (int i = 0; i < count; i++) {
            double cx = startX + i * stepX;
            boolean isDest = (i == count - 1);

            gc.setFill(isDest ? Color.web("#10b981") : Color.web("#fbbf24"));
            gc.fillOval(cx - 7, y - 7, 14, 14);
            gc.setStroke(Color.web("#18181b"));
            gc.setLineWidth(2);
            gc.strokeOval(cx - 7, y - 7, 14, 14);

            gc.setFill(Color.web("#ffffff"));
            gc.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
            String label = isDest ? hubs[i] + " (" + order.getFamousLandmark() + ")" : hubs[i];
            gc.fillText(label, Math.max(18, cx - 42), 68);
        }

        // Rider Live Beacon Position based on Status
        String st = order.getStatus();
        double riderProgress = st.equals("Order Confirmed") ? 0.05 :
                               st.equals("Kitchen Preparing") ? 0.25 :
                               st.equals("Out for Delivery") ? 0.68 : 1.0;
        double rx = startX + (endX - startX) * riderProgress;
        gc.setFill(Color.web("#38bdf8"));
        gc.fillRoundRect(rx - 22, 8, 44, 17, 8, 8);
        gc.setFill(Color.web("#0f172a"));
        gc.setFont(Font.font("Segoe UI", FontWeight.BOLD, 9.5));
        gc.fillText("RIDER", rx - 15, 20);
    }

    private Label createStepPill(String text) {
        Label lbl = new Label(text);
        lbl.setPadding(new Insets(8, 16, 8, 16));
        lbl.setStyle("-fx-background-color: #f4f4f5; -fx-text-fill: #71717a; -fx-font-weight: bold; -fx-font-size: 12px; -fx-background-radius: 20;");
        return lbl;
    }

    private void updateLiveTrackingSteps(Order order) {
        activeTrackedOrder = order;
        String activeStepStyle = "-fx-background-color: " + EMERALD_GREEN + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 12px; -fx-background-radius: 20;";
        String inactiveStepStyle = "-fx-background-color: #f4f4f5; -fx-text-fill: #71717a; -fx-font-weight: bold; -fx-font-size: 12px; -fx-background-radius: 20;";

        String st = order.getStatus();
        step1Lbl.setStyle(activeStepStyle);
        step2Lbl.setStyle(st.equals("Kitchen Preparing") || st.equals("Out for Delivery") || st.equals("Delivered") ? activeStepStyle : inactiveStepStyle);
        step3Lbl.setStyle(st.equals("Out for Delivery") || st.equals("Delivered") ? activeStepStyle : inactiveStepStyle);
        step4Lbl.setStyle(st.equals("Delivered") ? activeStepStyle : inactiveStepStyle);

        trackRiderNameLbl.setText("🛵 Assigned Rider: " + order.getRiderName() + " (★ " + order.getRiderRating() + ")   •   Status: " + st);
        trackRiderMetaLbl.setText("Contact: " + order.getRiderPhone() + "   |   Vehicle: " + order.getRiderBike() + "   |   Drop-off: " + order.getDropoffStyle());
        trackAddressMetaLbl.setText("📍 Destination: " + order.getFullAddress() + ", " + order.getDeliveryArea() + "   (Famous Landmark: " + order.getFamousLandmark() + ")");

        if (st.equals("Delivered")) {
            trackEtaBadgeLbl.setText("✓ DELIVERED");
        } else if (st.equals("Cancelled")) {
            trackEtaBadgeLbl.setText("✕ CANCELLED");
        } else {
            trackEtaBadgeLbl.setText("⏱ Arriving in ~" + order.getEtaMinutes() + " mins");
        }

        drawGpsRadar(order);
        trackingRouteInspector.setText(order.toString() +
                "\n" + order.getFormattedRoutePath() +
                "  |  Chef Note: " + order.getChefNotes() +
                "  |  Cutlery: " + (order.isIncludeCutlery() ? "Included" : "No Cutlery"));
    }

    private void updateCategoryButtonStyles() {
        for (javafx.scene.Node node : categoryButtonsRow.getChildren()) {
            if (node instanceof Button) {
                Button btn = (Button) node;
                String catName = (String) btn.getUserData();
                if (catName.equalsIgnoreCase(selectedCategory)) {
                    btn.setStyle("-fx-background-color: " + DEEP_CHARCOAL + "; -fx-text-fill: #fbbf24; -fx-font-weight: bold; -fx-font-size: 11px; -fx-background-radius: 16; -fx-padding: 5 11; -fx-cursor: hand;");
                } else {
                    btn.setStyle("-fx-background-color: #f4f4f5; -fx-text-fill: #3f3f46; -fx-font-weight: bold; -fx-font-size: 11px; -fx-background-radius: 16; -fx-border-color: #e4e4e7; -fx-border-radius: 16; -fx-padding: 5 11; -fx-cursor: hand;");
                }
            }
        }
    }

    private void applyAllFilters() {
        String areaFilter = userAreaFilterCombo.getValue();
        String restFilter = restaurantFilterCombo.getValue();
        String q = searchInput.getText().trim().toLowerCase();

        CustomLinkedList filtered = new CustomLinkedList();
        CustomLinkedList.Node curr = menuList.getHead();
        while (curr != null) {
            boolean matchesArea = (areaFilter == null || areaFilter.equals("All Areas")
                    || curr.data.getServiceArea().equalsIgnoreCase(areaFilter));
            boolean matchesRest = (restFilter == null || restFilter.startsWith("All Restaurants")
                    || curr.data.getRestaurantName().equalsIgnoreCase(restFilter));
            boolean matchesCat = (selectedCategory == null || selectedCategory.equals("All")
                    || (selectedCategory.equals("♥ Favorites") && curr.data.isFavorite())
                    || curr.data.getCategory().equalsIgnoreCase(selectedCategory));
            boolean matchesQuery = q.isEmpty()
                    || curr.data.getName().toLowerCase().contains(q)
                    || curr.data.getRestaurantName().toLowerCase().contains(q)
                    || curr.data.getChefBadge().toLowerCase().contains(q)
                    || curr.data.getCategory().toLowerCase().contains(q);

            if (matchesArea && matchesRest && matchesCat && matchesQuery) {
                filtered.addOrIncrement(curr.data);
            }
            curr = curr.next;
        }
        renderMenuGrid(filtered.toArray());
    }

    // =========================================================================
    // MICHELIN-GRADE EDITORIAL FOOD CARD BUILDER
    // =========================================================================
    private void renderMenuGrid(FoodItem[] items) {
        menuCardsGrid.getChildren().clear();
        for (FoodItem item : items) {
            VBox card = new VBox(5);
            card.setPrefWidth(252);
            card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-border-color: #e4e4e7; -fx-border-radius: 12;");
            card.setEffect(createDropShadow(8, 0.10));

            card.setOnMouseEntered(e -> {
                card.setTranslateY(-3);
                card.setEffect(createDropShadow(14, 0.18));
            });
            card.setOnMouseExited(e -> {
                card.setTranslateY(0);
                card.setEffect(createDropShadow(8, 0.10));
            });

            StackPane mediaBanner = createDishMediaBanner(item);

            VBox infoBox = new VBox(4);
            infoBox.setPadding(new Insets(6, 12, 12, 12));

            Label restBadge = new Label(item.getRestaurantName().toUpperCase() + " • " + item.getCategory());
            restBadge.setTextFill(Color.web("#b45309"));
            restBadge.setFont(Font.font("Segoe UI", FontWeight.BOLD, 9.5));

            Label dishTitle = new Label(item.getName());
            dishTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
            dishTitle.setTextFill(Color.web(DEEP_CHARCOAL));
            dishTitle.setWrapText(true);
            dishTitle.setPrefHeight(34);

            Label chefNoteLbl = new Label("✦ " + item.getChefBadge() + "  •  " + item.getCalories() + " kcal");
            chefNoteLbl.setFont(Font.font("Segoe UI", 10.5));
            chefNoteLbl.setTextFill(Color.web("#71717a"));

            HBox bottomActionRow = new HBox();
            bottomActionRow.setAlignment(Pos.CENTER_LEFT);
            bottomActionRow.setPadding(new Insets(3, 0, 0, 0));

            Label priceLbl = new Label("Rs. " + (int) item.getPrice());
            priceLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
            priceLbl.setTextFill(Color.web(DEEP_CHARCOAL));

            Region sp = new Region();
            HBox.setHgrow(sp, Priority.ALWAYS);

            Button btnAdd = createShadowButton("+ Add to Bag", CHAMPAGNE_GOLD);
            btnAdd.setOnAction(e -> {
                cartList.addOrIncrement(item);
                updateCartVisibilityAndTotals();
            });

            bottomActionRow.getChildren().addAll(priceLbl, sp, btnAdd);
            infoBox.getChildren().addAll(restBadge, dishTitle, chefNoteLbl, bottomActionRow);

            card.getChildren().addAll(mediaBanner, infoBox);
            menuCardsGrid.getChildren().add(card);
        }
    }

    private double calculateCartSubtotal() {
        double subtotal = 0;
        CustomLinkedList.Node curr = cartList.getHead();
        while (curr != null) {
            subtotal += (curr.data.getPrice() * curr.quantity);
            curr = curr.next;
        }
        return subtotal;
    }

    private double calculatePromoDiscount(double subtotal) {
        if (appliedPromoCode.equals("WELCOME15")) return subtotal * 0.15;
        if (appliedPromoCode.equals("BITESWIFT100")) return Math.min(subtotal, 100);
        return 0;
    }

    private void updateCartVisibilityAndTotals() {
        int count = cartList.size();
        headerCartBtn.setText("🛍 Bag: " + count + (count == 1 ? " Item" : " Items"));

        if (count == 0) {
            cartDrawerPanel.setVisible(false);
            cartDrawerPanel.setManaged(false);
            return;
        }

        cartDrawerPanel.setVisible(true);
        cartDrawerPanel.setManaged(true);

        cartItemsContainer.getChildren().clear();
        CustomLinkedList.Node curr = cartList.getHead();
        while (curr != null) {
            FoodItem f = curr.data;
            int qty = curr.quantity;

            HBox itemRow = new HBox(6);
            itemRow.setPadding(new Insets(6, 8, 6, 8));
            itemRow.setAlignment(Pos.CENTER_LEFT);
            itemRow.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8; -fx-border-color: #e4e4e7; -fx-border-radius: 8;");

            VBox nameCol = new VBox(2);
            Label nLbl = new Label(f.getName());
            nLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
            Label rLbl = new Label("Rs. " + (int) (f.getPrice() * qty) + " (" + qty + " × Rs. " + (int) f.getPrice() + ")");
            rLbl.setFont(Font.font("Segoe UI", 10));
            rLbl.setTextFill(Color.web("#52525b"));
            nameCol.getChildren().addAll(nLbl, rLbl);

            Region sp = new Region();
            HBox.setHgrow(sp, Priority.ALWAYS);

            Button btnMinus = new Button("-");
            btnMinus.setStyle("-fx-background-color: #f4f4f5; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;");
            btnMinus.setOnAction(e -> {
                cartList.decrementOrRemove(f.getId());
                updateCartVisibilityAndTotals();
            });

            Label qtyLbl = new Label(String.valueOf(qty));
            qtyLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));

            Button btnPlus = new Button("+");
            btnPlus.setStyle("-fx-background-color: #fef3c7; -fx-text-fill: #92400e; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;");
            btnPlus.setOnAction(e -> {
                cartList.addOrIncrement(f);
                updateCartVisibilityAndTotals();
            });

            itemRow.getChildren().addAll(nameCol, sp, btnMinus, qtyLbl, btnPlus);
            cartItemsContainer.getChildren().add(itemRow);

            curr = curr.next;
        }

        double subtotal = calculateCartSubtotal();
        double discount = calculatePromoDiscount(subtotal);
        double deliveryFee = appliedPromoCode.equals("FREEDEL") ? 0 : 100;
        double grandTotal = Math.max(0, subtotal - discount + deliveryFee);

        cartSubtotalLabel.setText("Subtotal (" + count + " items): Rs. " + (int) subtotal);
        cartDiscountLabel.setText("Voucher Discount" + (appliedPromoCode.isEmpty() ? "" : " (" + appliedPromoCode + ")") + ": - Rs. " + (int) discount);
        cartDeliveryFeeLabel.setText("Delivery Fee: Rs. " + (int) deliveryFee);
        cartGrandTotalLabel.setText("Total Payable: Rs. " + (int) grandTotal);
    }

    // =========================================================================
    // VIEW 3: ELITE RESTAURANT MANAGEMENT & BUSINESS ANALYTICS CONSOLE
    // =========================================================================
    private VBox buildAdminPanel() {
        VBox wrapper = new VBox(12);
        wrapper.setPadding(new Insets(16, 20, 18, 20));

        HBox topAdminHeader = new HBox();
        topAdminHeader.setAlignment(Pos.CENTER_LEFT);
        Label headerLbl = new Label("Executive Restaurant Operations & Dispatch Console");
        headerLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 19));
        headerLbl.setTextFill(Color.web(DEEP_CHARCOAL));
        topAdminHeader.getChildren().add(headerLbl);

        HBox adminKpiRow = new HBox(12);
        kpiMenuCount = createMetricBox(adminKpiRow, "CURATED MENU DISHES", "0", DEEP_CHARCOAL);
        kpiUrgentCount = createMetricBox(adminKpiRow, "EXPRESS ORDERS (PRIORITY)", "0", ROYAL_BURGUNDY);
        kpiNormalCount = createMetricBox(adminKpiRow, "STANDARD ORDERS (QUEUE)", "0", CHAMPAGNE_GOLD);
        kpiRevenue = createMetricBox(adminKpiRow, "GROSS REVENUE", "Rs. 0", EMERALD_GREEN);

        TabPane adminSubTabs = new TabPane();
        adminSubTabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        adminSubTabs.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
        VBox.setVgrow(adminSubTabs, Priority.ALWAYS);

        // --- SUB-TAB 1: ORDER DISPATCH & RIDER MANAGEMENT ---
        VBox dispatchTabContent = new VBox(12);
        dispatchTabContent.setPadding(new Insets(14));
        dispatchTabContent.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e4e4e7; -fx-border-radius: 0 0 10 10;");

        HBox dispatchActionBar = new HBox(10);
        dispatchActionBar.setAlignment(Pos.CENTER_LEFT);
        Label lblDispatchInfo = new Label("Select an order & update kitchen/rider milestone:");
        lblDispatchInfo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        lblDispatchInfo.setTextFill(Color.web("#3f3f46"));

        Region dspSp = new Region();
        HBox.setHgrow(dspSp, Priority.ALWAYS);

        Button btnPreparing = createShadowButton("2. Chef Preparing", "#3f3f46");
        Button btnDelivered = createShadowButton("4. Mark Delivered", EMERALD_GREEN);
        Button btnDispatchNext = createShadowButton("3. DISPATCH NEXT ORDER", CHAMPAGNE_GOLD);
        btnDispatchNext.setPadding(new Insets(9, 16, 9, 16));
        dispatchActionBar.getChildren().addAll(lblDispatchInfo, dspSp, btnPreparing, btnDispatchNext, btnDelivered);

        HBox queuesSplit = new HBox(14);
        VBox.setVgrow(queuesSplit, Priority.ALWAYS);

        VBox urgentBox = new VBox(6);
        HBox.setHgrow(urgentBox, Priority.ALWAYS);
        Label lblUrgent = new Label("EXPRESS PRIORITY DISPATCH QUEUE");
        lblUrgent.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        lblUrgent.setTextFill(Color.web(ROYAL_BURGUNDY));
        adminUrgentListView = new ListView<>();
        adminUrgentListView.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 11px;");
        adminUrgentListView.setPlaceholder(new Label("No express priority orders pending."));
        urgentBox.getChildren().addAll(lblUrgent, adminUrgentListView);

        VBox normalBox = new VBox(6);
        HBox.setHgrow(normalBox, Priority.ALWAYS);
        Label lblNormal = new Label("STANDARD DISPATCH QUEUE");
        lblNormal.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        lblNormal.setTextFill(Color.web("#b45309"));
        adminNormalListView = new ListView<>();
        adminNormalListView.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 11px;");
        adminNormalListView.setPlaceholder(new Label("No standard orders pending."));
        normalBox.getChildren().addAll(lblNormal, adminNormalListView);

        queuesSplit.getChildren().addAll(urgentBox, normalBox);

        Label lblInsp = new Label("Full Address, Famous Landmark, Chef Notes, Assigned Rider & Route Ticket:");
        lblInsp.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        selectedOrderInspector = new TextArea();
        selectedOrderInspector.setEditable(false);
        selectedOrderInspector.setPrefHeight(105);
        selectedOrderInspector.setPromptText("Click any order above to inspect full street address, famous landmark, chef notes, payment method & rider...");
        selectedOrderInspector.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 11.5px;");

        dispatchTabContent.getChildren().addAll(dispatchActionBar, queuesSplit, lblInsp, selectedOrderInspector);

        // --- SUB-TAB 2: MENU & RESTAURANT CATALOG MANAGEMENT ---
        VBox catalogTabContent = new VBox(12);
        catalogTabContent.setPadding(new Insets(14));
        catalogTabContent.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e4e4e7; -fx-border-radius: 0 0 10 10;");

        Label lblAddDish = new Label("Add New Signature Dish & Partner Restaurant");
        lblAddDish.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));

        HBox addFormRow = new HBox(8);
        TextField txtRest = new TextField(); txtRest.setPromptText("Restaurant Name");
        ComboBox<String> addZoneCombo = new ComboBox<>();
        addZoneCombo.getItems().addAll(deliveryGraph.getDeliveryAreas());
        addZoneCombo.setValue("Korangi");

        ComboBox<String> addCatCombo = new ComboBox<>();
        addCatCombo.getItems().addAll("Burgers", "Fast Food", "BBQ", "Desi", "Chinese", "Pizza", "Continental", "Desserts & Chai");
        addCatCombo.setValue("Burgers");

        TextField txtDish = new TextField(); txtDish.setPromptText("Dish Name");
        TextField txtPrice = new TextField(); txtPrice.setPromptText("Price (Rs.)"); txtPrice.setPrefWidth(95);
        TextField txtRating = new TextField(); txtRating.setPromptText("Rating (4.8)"); txtRating.setPrefWidth(85);
        Button btnAddMenu = createShadowButton("+ Add Dish", EMERALD_GREEN);

        addFormRow.getChildren().addAll(txtRest, addZoneCombo, addCatCombo, txtDish, txtPrice, txtRating, btnAddMenu);

        adminMenuListView = new ListView<>();
        adminMenuListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        adminMenuListView.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 11px;");
        VBox.setVgrow(adminMenuListView, Priority.ALWAYS);

        HBox selectedDishActionBar = new HBox(10);
        selectedDishActionBar.setAlignment(Pos.CENTER_LEFT);
        Label lblSelectedDish = new Label("Tip: Hold Ctrl/Shift to multi-select dishes for batch removal");
        lblSelectedDish.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        lblSelectedDish.setTextFill(Color.web("#3f3f46"));

        Region dishSp = new Region();
        HBox.setHgrow(dishSp, Priority.ALWAYS);

        Button btnUpdatePrice = createShadowButton("Edit Dish Price", DEEP_CHARCOAL);
        Button btnRemoveMenu = createShadowButton("Delete Selected Dish(es)", ROYAL_BURGUNDY);
        selectedDishActionBar.getChildren().addAll(lblSelectedDish, dishSp, btnUpdatePrice, btnRemoveMenu);

        catalogTabContent.getChildren().addAll(lblAddDish, addFormRow, adminMenuListView, selectedDishActionBar);

        // --- SUB-TAB 3: REGISTERED GUEST DIRECTORY & REVENUE ANALYTICS ---
        HBox analyticsTabContent = new HBox(16);
        analyticsTabContent.setPadding(new Insets(14));
        analyticsTabContent.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e4e4e7; -fx-border-radius: 0 0 10 10;");

        VBox bstCol = new VBox(8);
        HBox.setHgrow(bstCol, Priority.ALWAYS);
        Label lblBst = new Label("Registered Guests Directory (Loyalty Tiers, Addresses & Landmarks)");
        lblBst.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));

        HBox bstSearchRow = new HBox(8);
        TextField txtSearchCust = new TextField();
        txtSearchCust.setPromptText("Search by Phone or Username...");
        HBox.setHgrow(txtSearchCust, Priority.ALWAYS);
        Button btnSearchCust = createShadowButton("Find Guest", DEEP_CHARCOAL);
        Button btnRefreshBst = createShadowButton("Show All", CHAMPAGNE_GOLD);
        bstSearchRow.getChildren().addAll(txtSearchCust, btnSearchCust, btnRefreshBst);

        customerBstArea = new TextArea();
        customerBstArea.setEditable(false);
        customerBstArea.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 11.5px;");
        VBox.setVgrow(customerBstArea, Priority.ALWAYS);
        bstCol.getChildren().addAll(lblBst, bstSearchRow, customerBstArea);

        VBox routeCol = new VBox(8);
        HBox.setHgrow(routeCol, Priority.ALWAYS);
        Label lblRoute = new Label("Executive Financial & Zone Route Telemetry");
        lblRoute.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));

        FlowPane zoneButtonsPane = new FlowPane();
        zoneButtonsPane.setHgap(8);
        zoneButtonsPane.setVgap(8);

        businessAnalyticsArea = new TextArea();
        businessAnalyticsArea.setEditable(false);
        businessAnalyticsArea.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 11.5px;");
        VBox.setVgrow(businessAnalyticsArea, Priority.ALWAYS);

        for (String zone : deliveryGraph.getDeliveryAreas()) {
            Button zBtn = createShadowButton("Zone: " + zone, DEEP_CHARCOAL);
            zBtn.setOnAction(e -> {
                int stdEta = deliveryGraph.computeEtaMinutes(zone, false);
                int expEta = deliveryGraph.computeEtaMinutes(zone, true);
                String pathStr = String.join("  →  ", deliveryGraph.computeShortestHubSequence(zone));
                int km = deliveryGraph.computeShortestDistance(zone);
                businessAnalyticsArea.setText("ZONE TELEMETRY: " + zone.toUpperCase() +
                        "\nShortest Path: " + pathStr + " (" + km + " km)" +
                        "\nStandard Delivery ETA: ~" + stdEta + " mins" +
                        "\nExpress Priority ETA: ~" + expEta + " mins\n\n" + buildExecutiveSummaryText());
            });
            zoneButtonsPane.getChildren().add(zBtn);
        }

        routeCol.getChildren().addAll(lblRoute, zoneButtonsPane, businessAnalyticsArea);
        analyticsTabContent.getChildren().addAll(bstCol, routeCol);

        adminSubTabs.getTabs().addAll(
            new Tab(" 1. Live Dispatch & Riders ", dispatchTabContent),
            new Tab(" 2. Menu & Restaurants ", catalogTabContent),
            new Tab(" 3. Guests & Executive Analytics ", analyticsTabContent)
        );

        wrapper.getChildren().addAll(topAdminHeader, adminKpiRow, adminSubTabs);

        // --- ADMIN BUTTON & CLICK HANDLERS ---
        adminMenuListView.setOnMouseClicked(e -> {
            int count = adminMenuListView.getSelectionModel().getSelectedItems().size();
            if (count == 1) {
                FoodItem selected = adminMenuListView.getSelectionModel().getSelectedItem();
                lblSelectedDish.setText("Selected: [#" + selected.getId() + "] " + selected.getName() + " (Rs. " + (int) selected.getPrice() + ")");
            } else if (count > 1) {
                lblSelectedDish.setText("Multiple Selected: " + count + " dishes ready for batch deletion");
            }
        });

        adminUrgentListView.setOnMouseClicked(e -> {
            Order selected = adminUrgentListView.getSelectionModel().getSelectedItem();
            if (selected != null) selectedOrderInspector.setText(formatAdminOrderTicket(selected));
        });

        adminNormalListView.setOnMouseClicked(e -> {
            Order selected = adminNormalListView.getSelectionModel().getSelectedItem();
            if (selected != null) selectedOrderInspector.setText(formatAdminOrderTicket(selected));
        });

        btnAddMenu.setOnAction(e -> {
            try {
                String r = txtRest.getText().trim();
                String z = addZoneCombo.getValue();
                String c = addCatCombo.getValue();
                String d = txtDish.getText().trim();
                double p = Double.parseDouble(txtPrice.getText().trim());
                double rate = txtRating.getText().trim().isEmpty() ? 4.8 : Double.parseDouble(txtRating.getText().trim());

                if (r.isEmpty() || d.isEmpty()) {
                    alert("Missing Fields", "Enter restaurant and dish name.");
                    return;
                }
                menuList.addOrIncrement(new FoodItem(nextFoodId++, r, z, d, p, c, rate, 20, "Chef's New Creation", 680));
                txtRest.clear(); txtDish.clear(); txtPrice.clear(); txtRating.clear();
                refreshAllUI();
                alert("Dish Added", d + " (" + r + " - " + z + ") added to menu!");
            } catch (NumberFormatException ex) {
                alert("Invalid Number", "Price and Rating must be valid numbers.");
            }
        });

        btnUpdatePrice.setOnAction(e -> {
            FoodItem selected = adminMenuListView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                alert("No Dish Selected", "Please click on a dish in the list above first.");
                return;
            }
            TextInputDialog priceDialog = new TextInputDialog(String.valueOf((int) selected.getPrice()));
            priceDialog.setTitle("Update Dish Price");
            priceDialog.setHeaderText("Updating Price for: " + selected.getName());
            priceDialog.setContentText("Enter New Price (Rs.):");
            Optional<String> res = priceDialog.showAndWait();
            res.ifPresent(val -> {
                try {
                    double newP = Double.parseDouble(val.trim());
                    selected.setPrice(newP);
                    refreshAllUI();
                    lblSelectedDish.setText("Updated: [#" + selected.getId() + "] " + selected.getName() + " (Rs. " + (int) newP + ")");
                } catch (NumberFormatException ex) {
                    alert("Invalid Price", "Please enter a valid numeric price.");
                }
            });
        });

        btnRemoveMenu.setOnAction(e -> {
            var selectedItems = adminMenuListView.getSelectionModel().getSelectedItems();
            if (selectedItems == null || selectedItems.isEmpty()) {
                alert("No Dish Selected", "Select one or multiple dishes in the list above to delete.");
                return;
            }
            int[] idsToDelete = new int[selectedItems.size()];
            for (int i = 0; i < selectedItems.size(); i++) {
                idsToDelete[i] = selectedItems.get(i).getId();
            }
            for (int id : idsToDelete) {
                menuList.removeById(id);
            }
            lblSelectedDish.setText("Deleted " + idsToDelete.length + " dish(es) from menu.");
            refreshAllUI();
        });

        btnPreparing.setOnAction(e -> {
            Order sel = adminUrgentListView.getSelectionModel().getSelectedItem();
            if (sel == null) sel = adminNormalListView.getSelectionModel().getSelectedItem();
            if (sel == null) {
                alert("No Order Selected", "Click an order in Express or Standard queue first.");
                return;
            }
            sel.setStatus("Kitchen Preparing");
            selectedOrderInspector.setText(formatAdminOrderTicket(sel));
            refreshAllUI();
        });

        btnDelivered.setOnAction(e -> {
            Order sel = adminUrgentListView.getSelectionModel().getSelectedItem();
            if (sel == null) sel = adminNormalListView.getSelectionModel().getSelectedItem();
            if (sel == null) {
                alert("No Order Selected", "Click an order in Express or Standard queue first.");
                return;
            }
            sel.setStatus("Delivered");
            selectedOrderInspector.setText(formatAdminOrderTicket(sel));
            refreshAllUI();
        });

        btnDispatchNext.setOnAction(e -> {
            Order dispatched = null;
            if (!urgentHeap.isEmpty()) dispatched = urgentHeap.extractMin();
            else if (!standardQueue.isEmpty()) dispatched = standardQueue.dequeue();

            if (dispatched == null) {
                alert("All Clear", "No pending orders in Express or Standard Queue.");
                return;
            }
            if (!dispatched.getStatus().equals("Cancelled")) {
                dispatched.setStatus("Out for Delivery");
            }
            refreshAllUI();

            if (dispatched.getStatus().equals("Cancelled")) {
                alert("Cancelled Order Skipped", "Order #" + dispatched.getOrderId() + " was already cancelled by guest.");
            } else {
                selectedOrderInspector.setText(formatAdminOrderTicket(dispatched));
                alert("Order Dispatched!", "Order #" + dispatched.getOrderId() +
                        " handed over to " + dispatched.getRiderName() + " (" + dispatched.getRiderPhone() + ")\n" +
                        "Address: " + dispatched.getFullAddress() + " (Near " + dispatched.getFamousLandmark() + ")");
            }
        });

        btnSearchCust.setOnAction(e -> {
            String query = txtSearchCust.getText().trim();
            if (query.isEmpty()) {
                alert("Enter Query", "Enter a guest's phone number or username.");
                return;
            }
            Customer c = customerTree.findByPhone(query);
            if (c == null) c = customerTree.findByUsername(query);
            if (c != null) alert("Guest Found", c.toString());
            else alert("Not Found", "No registered guest matching '" + query + "'.");
        });

        btnRefreshBst.setOnAction(e -> customerBstArea.setText(customerTree.getInOrderRecords()));

        return wrapper;
    }

    private String buildExecutiveSummaryText() {
        double codRev = 0, easyRev = 0, jazzRev = 0, cardRev = 0;
        for (Order o : historyStack.toArray()) {
            if (!o.getStatus().equals("Cancelled")) {
                if (o.getPaymentMethod().equals("COD")) codRev += o.getTotalAmount();
                else if (o.getPaymentMethod().equals("EasyPaisa")) easyRev += o.getTotalAmount();
                else if (o.getPaymentMethod().equals("JazzCash")) jazzRev += o.getTotalAmount();
                else cardRev += o.getTotalAmount();
            }
        }
        return String.format("=== PAYMENT CHANNEL REVENUE BREAKDOWN ===\n" +
                "• Cash on Delivery (COD):  Rs. %.0f\n" +
                "• EasyPaisa Mobile:        Rs. %.0f\n" +
                "• JazzCash Wallet:         Rs. %.0f\n" +
                "• Debit / Credit Card:     Rs. %.0f\n" +
                "• Total Processed Orders:  %d",
                codRev, easyRev, jazzRev, cardRev, historyStack.size());
    }

    private String formatAdminOrderTicket(Order o) {
        return String.format("ORDER #%d  [%s]  |  Payment: %s  |  Drop-off: %s\nGuest: %s (%s)  |  Chef Note: %s\nAddress: %s, %s  |  Famous Landmark: %s\nAssigned Rider: %s (%s) • %s  |  ETA: ~%d mins\n%s",
                o.getOrderId(), o.getStatus(), o.getPaymentMethod(), o.getDropoffStyle(),
                o.getCustomerName(), o.getCustomerPhone(), o.getChefNotes(),
                o.getFullAddress(), o.getDeliveryArea(), o.getFamousLandmark(),
                o.getRiderName(), o.getRiderPhone(), o.getRiderBike(), o.getEtaMinutes(),
                o.getFormattedRoutePath());
    }

    private Label createMetricBox(HBox parent, String title, String value, String borderColor) {
        VBox box = new VBox(2);
        box.setPadding(new Insets(6, 12, 6, 12));
        HBox.setHgrow(box, Priority.ALWAYS);
        box.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8; -fx-border-color: " + borderColor + "; -fx-border-width: 0 0 0 4; -fx-border-radius: 8;");

        Label lblTitle = new Label(title);
        lblTitle.setTextFill(Color.web("#52525b"));
        lblTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 9));

        Label lblVal = new Label(value);
        lblVal.setTextFill(Color.web(DEEP_CHARCOAL));
        lblVal.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));

        box.getChildren().addAll(lblTitle, lblVal);
        parent.getChildren().add(box);
        return lblVal;
    }

    // =========================================================================
    // UI SHADOW & REFRESH HELPERS
    // =========================================================================
    private DropShadow createDropShadow(double radius, double opacity) {
        DropShadow shadow = new DropShadow();
        shadow.setRadius(radius);
        shadow.setOffsetY(3);
        shadow.setColor(Color.rgb(24, 24, 27, opacity));
        return shadow;
    }

    private VBox createElevatedCard() {
        VBox card = new VBox(8);
        card.setPadding(new Insets(12));
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12; -fx-border-color: #e4e4e7; -fx-border-radius: 12;");
        card.setEffect(createDropShadow(8, 0.07));
        return card;
    }

    private Button createShadowButton(String text, String bgHex) {
        Button btn = new Button(text);
        String baseStyle = "-fx-background-color: " + bgHex + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 11px; -fx-padding: 6 12; -fx-background-radius: 8; -fx-cursor: hand;";
        btn.setStyle(baseStyle);
        btn.setEffect(createDropShadow(5, 0.25));

        btn.setOnMouseEntered(e -> {
            btn.setOpacity(0.92);
            btn.setEffect(createDropShadow(9, 0.35));
        });
        btn.setOnMouseExited(e -> {
            btn.setOpacity(1.0);
            btn.setEffect(createDropShadow(5, 0.25));
        });
        return btn;
    }

    private void sortAndRenderGrid(boolean ascending, boolean byRating) {
        FoodItem[] arr = menuList.toArray();
        if (byRating) MergeSortHelper.sortByRating(arr);
        else MergeSortHelper.sortByPrice(arr, ascending);
        renderMenuGrid(arr);
    }

    private void refreshRestaurantFilterDropdown(String selectedArea) {
        restaurantFilterCombo.getItems().clear();
        String allLabel = (selectedArea == null || selectedArea.equals("All Areas"))
                ? "All Restaurants (22)"
                : "All Restaurants in " + selectedArea;
        restaurantFilterCombo.getItems().add(allLabel);

        CustomLinkedList.Node curr = menuList.getHead();
        while (curr != null) {
            boolean matchesZone = (selectedArea == null || selectedArea.equals("All Areas")
                    || curr.data.getServiceArea().equalsIgnoreCase(selectedArea));
            if (matchesZone) {
                String rName = curr.data.getRestaurantName();
                if (!restaurantFilterCombo.getItems().contains(rName)) {
                    restaurantFilterCombo.getItems().add(rName);
                }
            }
            curr = curr.next;
        }
        restaurantFilterCombo.setValue(allLabel);
    }

    private void refreshAllUI() {
        refreshRestaurantFilterDropdown(userAreaFilterCombo.getValue());
        applyAllFilters();

        adminMenuListView.getItems().clear();
        CustomLinkedList.Node curr = menuList.getHead();
        while (curr != null) {
            adminMenuListView.getItems().add(curr.data);
            curr = curr.next;
        }

        updateCartVisibilityAndTotals();
        updateMultiSelectBadge();

        userHistoryListView.getItems().clear();
        Order[] allOrders = historyStack.toArray();
        int myOrderCount = 0;
        Order latestMine = null;
        for (Order o : allOrders) {
            if (loggedInCustomer != null && o.getCustomerId() == loggedInCustomer.getId()) {
                userHistoryListView.getItems().add(o);
                if (latestMine == null) latestMine = o;
                myOrderCount++;
            }
        }
        navTrackingBtn.setText("LIVE ORDER TRACKING (" + myOrderCount + ")");
        if (latestMine != null) {
            updateLiveTrackingSteps(latestMine);
        } else {
            drawGpsRadar(null);
        }

        adminUrgentListView.getItems().clear();
        for (Order o : urgentHeap.toArray()) adminUrgentListView.getItems().add(o);

        adminNormalListView.getItems().clear();
        for (Order o : standardQueue.toArray()) adminNormalListView.getItems().add(o);

        customerBstArea.setText(customerTree.getInOrderRecords());
        businessAnalyticsArea.setText(buildExecutiveSummaryText());

        kpiMenuCount.setText(String.valueOf(menuList.size()));
        kpiUrgentCount.setText(String.valueOf(urgentHeap.size()));
        kpiNormalCount.setText(String.valueOf(standardQueue.size()));
        kpiRevenue.setText(String.format("Rs. %.0f", totalRevenue));
    }

    private void alert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
