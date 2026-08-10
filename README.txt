# ============================================================
# 1. FIND MINIMUM AND MAXIMUM IN AN ARRAY
# Time: O(n)
# Space: O(1)
# ============================================================


def find_min_max(arr):
    minimum = arr[0]
    maximum = arr[0]


    for i in range(1, len(arr)):
        if arr[i] < minimum:
            minimum = arr[i]


        if arr[i] > maximum:
            maximum = arr[i]


    return minimum, maximum




arr = [7, 2, 9, 4, 1, 6]
minimum, maximum = find_min_max(arr)


print("1. Minimum:", minimum)
print("   Maximum:", maximum)




# ============================================================
# 2. SECOND LARGEST NUMBER
# Time: O(n)
# Space: O(1)
# ============================================================


def second_largest(arr):
    largest = float('-inf')
    second = float('-inf')


    for num in arr:
        if num > largest:
            second = largest
            largest = num


        elif num > second and num != largest:
            second = num


    if second == float('-inf'):
        return None


    return second




arr = [10, 5, 8, 20, 15]


result = second_largest(arr)


if result is None:
    print("2. No second largest element")
else:
    print("2. Second largest:", result)




# ============================================================
# 3. KMP - COUNT OCCURRENCES OF SUBSTRING
# Time: O(n + m)
# Space: O(m)
# ============================================================


def compute_lps(substring):
    m = len(substring)


    lps = [0] * m


    i = 1
    j = 0


    while i < m:


        if substring[i] == substring[j]:
            lps[i] = j + 1
            i += 1
            j += 1


        elif j > 0:
            j = lps[j - 1]


        else:
            lps[i] = 0
            i += 1


    return lps




def kmp_search(string, substring):


    if len(substring) == 0:
        return 0


    n = len(string)
    m = len(substring)


    lps = compute_lps(substring)


    i = 0
    j = 0
    count = 0


    while i < n:


        if string[i] == substring[j]:
            i += 1
            j += 1


            if j == m:
                count += 1


                # Allows overlapping occurrences
                j = lps[j - 1]


        elif j > 0:
            j = lps[j - 1]


        else:
            i += 1


    return count




string = "ABABABA"
substring = "ABA"


print("3. Number of occurrences:", kmp_search(string, substring))




# ============================================================
# 4. SELECTION SORT FOR STRING DATA
# Print comparisons and swaps
# Time: O(n^2)
# Space: O(1)
# ============================================================


def selection_sort_strings(arr):


    comparisons = 0
    swaps = 0


    n = len(arr)


    for i in range(n - 1):


        min_index = i


        for j in range(i + 1, n):


            comparisons += 1


            if arr[j] < arr[min_index]:
                min_index = j


        if min_index != i:
            arr[i], arr[min_index] = arr[min_index], arr[i]
            swaps += 1


    return comparisons, swaps




strings = ["banana", "apple", "orange", "grape", "mango"]


comparisons, swaps = selection_sort_strings(strings)


print("4. Sorted strings:", strings)
print("   Comparisons:", comparisons)
print("   Swaps:", swaps)




# ============================================================
# 5. BINARY SEARCH FOR STRING DATA
# Time: O(log n)
# Space: O(1)
# IMPORTANT: Array must already be sorted
# ============================================================


def binary_search_strings(arr, target):


    low = 0
    high = len(arr) - 1
    comparisons = 0


    while low <= high:


        mid = (low + high) // 2


        comparisons += 1


        if arr[mid] == target:
            return mid, comparisons


        elif arr[mid] < target:
            low = mid + 1


        else:
            high = mid - 1


    return -1, comparisons




strings = ["apple", "banana", "grape", "mango", "orange"]


target = "mango"


index, comparisons = binary_search_strings(strings, target)


print("5. Index:", index)
print("   Comparisons:", comparisons)




# ============================================================
# 6. CLOSEST / NEAREST PAIR OF POINTS
# Brute force version:
# Time: O(n^2)
# Space: O(1)
#
# This is simpler to implement.
# A divide-and-conquer version can achieve O(n log n).
# ============================================================


import math




def distance(p1, p2):
    return math.sqrt(
        (p1[0] - p2[0]) ** 2 +
        (p1[1] - p2[1]) ** 2
    )




def closest_pair(points):


    minimum_distance = float('inf')
    pair = None


    n = len(points)


    for i in range(n):
        for j in range(i + 1, n):


            d = distance(points[i], points[j])


            if d < minimum_distance:
                minimum_distance = d
                pair = (points[i], points[j])


    return pair, minimum_distance




points = [(0, 0), (5, 5), (1, 1), (10, 10)]


pair, minimum_distance = closest_pair(points)


print("6. Closest pair:", pair)
print("   Distance:", minimum_distance)




# ============================================================
# 7. FRACTIONAL KNAPSACK
# Time: O(n log n) because of sorting
# Space: O(n)
# ============================================================


def fractional_knapsack(weights, profits, capacity):


    items = []


    for i in range(len(weights)):
        ratio = profits[i] / weights[i]
        items.append((ratio, weights[i], profits[i]))


    # Sort by profit/weight ratio
    items.sort(reverse=True)


    total_profit = 0


    for ratio, weight, profit in items:


        if capacity >= weight:
            capacity -= weight
            total_profit += profit


        else:
            fraction = capacity / weight
            total_profit += profit * fraction
            break


    return total_profit




weights = [10, 20, 30]
profits = [60, 100, 120]


capacity = 50


print("7. Maximum profit:",
      fractional_knapsack(weights, profits, capacity))




# ============================================================
# 8. MINIMUM SPANNING TREE - ADJACENCY MATRIX
# PRIM'S ALGORITHM
# Time: O(V^2)
# Space: O(V)
# ============================================================


def prim_matrix(graph):


    n = len(graph)


    selected = [False] * n


    selected[0] = True


    edges = []
    total_cost = 0


    for _ in range(n - 1):


        minimum = float('inf')
        x = -1
        y = -1


        for i in range(n):


            if selected[i]:


                for j in range(n):


                    if not selected[j] and graph[i][j] != 0:


                        if graph[i][j] < minimum:
                            minimum = graph[i][j]
                            x = i
                            y = j


        selected[y] = True


        edges.append((x, y, minimum))
        total_cost += minimum


    return edges, total_cost




graph = [
    [0, 2, 3, 0],
    [2, 0, 1, 4],
    [3, 1, 0, 5],
    [0, 4, 5, 0]
]


edges, cost = prim_matrix(graph)


print("8. MST edges:")


for edge in edges:
    print(edge)


print("   Total cost:", cost)




# ============================================================
# 9. MINIMUM SPANNING TREE - ADJACENCY LIST
# KRUSKAL'S ALGORITHM
# Time: O(E log E)
# Space: O(V + E)
# ============================================================


def find(parent, vertex):


    if parent[vertex] != vertex:
        parent[vertex] = find(parent, parent[vertex])


    return parent[vertex]




def union(parent, rank, x, y):


    root_x = find(parent, x)
    root_y = find(parent, y)


    if root_x == root_y:
        return False


    if rank[root_x] < rank[root_y]:
        parent[root_x] = root_y


    elif rank[root_x] > rank[root_y]:
        parent[root_y] = root_x


    else:
        parent[root_y] = root_x
        rank[root_x] += 1


    return True




def kruskal(vertices, edges):


    # edges = [(weight, u, v)]
    edges.sort()


    parent = []
    rank = [0] * vertices


    for i in range(vertices):
        parent.append(i)


    mst = []
    total_cost = 0


    for weight, u, v in edges:


        if union(parent, rank, u, v):


            mst.append((u, v, weight))
            total_cost += weight


            if len(mst) == vertices - 1:
                break


    return mst, total_cost




vertices = 4


edges = [
    (2, 0, 1),
    (3, 0, 2),
    (1, 1, 2),
    (4, 1, 3),
    (5, 2, 3)
]


mst, cost = kruskal(vertices, edges)


print("9. MST edges:")


for edge in mst:
    print(edge)


print("   Total cost:", cost)




# ============================================================
# 10. SHORTEST PATH - DIJKSTRA'S ALGORITHM
# Time: O(V^2)
# Space: O(V)
# ============================================================


def dijkstra(graph, source):


    n = len(graph)


    distance = [float('inf')] * n
    visited = [False] * n


    distance[source] = 0


    for _ in range(n):


        minimum = float('inf')
        current = -1


        for i in range(n):


            if not visited[i] and distance[i] < minimum:
                minimum = distance[i]
                current = i


        if current == -1:
            break


        visited[current] = True


        for i in range(n):


            if graph[current][i] != 0:


                new_distance = distance[current] + graph[current][i]


                if new_distance < distance[i]:
                    distance[i] = new_distance


    return distance




graph = [
    [0, 4, 1, 0],
    [4, 0, 2, 5],
    [1, 2, 0, 8],
    [0, 5, 8, 0]
]


source = 0


print("10. Shortest distances:",
      dijkstra(graph, source))




# ============================================================
# 11. MINIMUM COIN CHANGE
# Dynamic Programming
# Time: O(amount * number_of_coins)
# Space: O(amount)
# ============================================================


def minimum_coins(coins, amount):


    dp = [float('inf')] * (amount + 1)


    dp[0] = 0


    for i in range(1, amount + 1):


        for coin in coins:


            if coin <= i:


                dp[i] = min(
                    dp[i],
                    dp[i - coin] + 1
                )


    if dp[amount] == float('inf'):
        return -1


    return dp[amount]




coins = [1, 2, 5]
amount = 11


print("11. Minimum coins:",
      minimum_coins(coins, amount))




# ============================================================
# 12. FRACTIONAL KNAPSACK - TEST DIFFERENT DATA
# Time: O(n log n)
# ============================================================


def test_knapsack(weights, profits, capacity):


    result = fractional_knapsack(
        weights,
        profits,
        capacity
    )


    print("Weights:", weights)
    print("Profits:", profits)
    print("Capacity:", capacity)
    print("Maximum profit:", result)
    print()




print("12. Fractional Knapsack Tests")


test_knapsack(
    [10, 20, 30],
    [60, 100, 120],
    50
)


test_knapsack(
    [5, 10, 15],
    [30, 40, 45],
    20
)


test_knapsack(
    [2, 3, 5],
    [20, 30, 50],
    7
)




# ============================================================
# 13. QUICK SORT FOR STRING DATA
# Display pass-by-pass output and comparisons
# Average Time: O(n log n)
# Worst Time: O(n^2)
# Space: O(log n) average recursion
# ============================================================


def quick_sort_strings(arr, low, high, counter):


    if low < high:


        pivot = arr[high]


        i = low - 1


        for j in range(low, high):


            counter[0] += 1


            if arr[j] <= pivot:


                i += 1


                arr[i], arr[j] = arr[j], arr[i]


        arr[i + 1], arr[high] = arr[high], arr[i + 1]


        pivot_index = i + 1


        print("Pass:", arr)


        quick_sort_strings(
            arr,
            low,
            pivot_index - 1,
            counter
        )


        quick_sort_strings(
            arr,
            pivot_index + 1,
            high,
            counter
        )




strings = [
    "banana",
    "apple",
    "orange",
    "grape",
    "mango"
]


counter = [0]


quick_sort_strings(
    strings,
    0,
    len(strings) - 1,
    counter
)


print("13. Sorted:", strings)
print("    Total comparisons:", counter[0])




# ============================================================
# 14. JOB SEQUENCING WITH DEADLINES
# Maximize profit
# Time: O(n^2) in this implementation
# Space: O(n)
# ============================================================


def job_sequencing(jobs):


    # jobs = [(job_id, deadline, profit)]


    jobs.sort(
        key=lambda x: x[2],
        reverse=True
    )


    max_deadline = 0


    for job in jobs:
        max_deadline = max(
            max_deadline,
            job[1]
        )


    slots = [None] * (max_deadline + 1)


    total_profit = 0
    selected_jobs = []


    for job_id, deadline, profit in jobs:


        for j in range(deadline, 0, -1):


            if slots[j] is None:


                slots[j] = job_id
                selected_jobs.append(job_id)
                total_profit += profit


                break


    return selected_jobs, total_profit




jobs = [
    ("J1", 2, 100),
    ("J2", 1, 50),
    ("J3", 2, 70),
    ("J4", 1, 40),
    ("J5", 3, 60)
]


selected, profit = job_sequencing(jobs)


print("14. Selected jobs:", selected)
print("    Maximum profit:", profit)




# ============================================================
# 15. MERGE SORT FOR STRING DATA
# Display pass-by-pass output and comparisons
# Time: O(n log n)
# Space: O(n)
# ============================================================


def merge_sort_strings(arr, counter):


    if len(arr) <= 1:
        return arr


    mid = len(arr) // 2


    left = merge_sort_strings(
        arr[:mid],
        counter
    )


    right = merge_sort_strings(
        arr[mid:],
        counter
    )


    merged = []


    i = 0
    j = 0


    while i < len(left) and j < len(right):


        counter[0] += 1


        if left[i] <= right[j]:
            merged.append(left[i])
            i += 1


        else:
            merged.append(right[j])
            j += 1


    while i < len(left):
        merged.append(left[i])
        i += 1


    while j < len(right):
        merged.append(right[j])
        j += 1


    print("Pass:", merged)


    return merged




strings = [
    "banana",
    "apple",
    "orange",
    "grape",
    "mango"
]


counter = [0]


sorted_strings = merge_sort_strings(
    strings,
    counter
)


print("15. Sorted:", sorted_strings)
print("    Total comparisons:", counter[0])




# ============================================================
# 16. CONTAINER WITH MOST WATER
# Two Pointer Algorithm
# Time: O(n)
# Space: O(1)
# ============================================================


def max_water(height):


    left = 0
    right = len(height) - 1


    maximum = 0


    while left < right:


        width = right - left


        current_height = min(
            height[left],
            height[right]
        )


        area = width * current_height


        maximum = max(maximum, area)


        if height[left] < height[right]:
            left += 1


        else:
            right -= 1


    return maximum




height = [1, 8, 6, 2, 5, 4, 8, 3, 7]


print("16. Maximum water:", max_water(height))




# ============================================================
# 17. MODIFIED BUBBLE SORT FOR STRING DATA
# Stops early if array is already sorted
# Time: O(n^2) worst case
# Best: O(n)
# Space: O(1)
# ============================================================


def modified_bubble_sort(arr):


    comparisons = 0
    swaps = 0


    n = len(arr)


    for i in range(n - 1):


        swapped = False


        for j in range(n - i - 1):


            comparisons += 1


            if arr[j] > arr[j + 1]:


                arr[j], arr[j + 1] = (
                    arr[j + 1],
                    arr[j]
                )


                swaps += 1
                swapped = True


        print("Pass:", arr)


        if not swapped:
            break


    return comparisons, swaps




strings = [
    "banana",
    "apple",
    "orange",
    "grape",
    "mango"
]


comparisons, swaps = modified_bubble_sort(strings)


print("17. Sorted:", strings)
print("    Comparisons:", comparisons)
print("    Swaps:", swaps)




# ============================================================
# 18. FIND ALL 3-DIGIT PASSWORD COMBINATIONS
# Brute Force
# Time: O(1000)
# Space: O(1) if printed directly
# ============================================================


def generate_passwords():


    for i in range(1000):


        password = f"{i:03d}"


        print(password)




print("18. All 3-digit combinations:")


generate_passwords()




# ============================================================
# 19. LONGEST COMMON SUBSTRING
# Characters can be A, T, C, G
# Dynamic Programming
# Time: O(n * m)
# Space: O(n * m)
# ============================================================


def longest_common_substring(string1, string2):


    n = len(string1)
    m = len(string2)


    dp = [
        [0] * (m + 1)
        for _ in range(n + 1)
    ]


    maximum = 0
    end_index = 0


    for i in range(1, n + 1):


        for j in range(1, m + 1):


            if string1[i - 1] == string2[j - 1]:


                dp[i][j] = dp[i - 1][j - 1] + 1


                if dp[i][j] > maximum:


                    maximum = dp[i][j]
                    end_index = i


            else:
                dp[i][j] = 0


    result = string1[
        end_index - maximum:end_index
    ]


    return result




string1 = "ACCTGAA"
string2 = "TCTGAC"


print("19. Longest common substring:",
      longest_common_substring(string1, string2))




# ============================================================
# 20. SEARCH IN CIRCULARLY SORTED ARRAY
# Modified Binary Search
# Time: O(log n)
# Space: O(1)
# ============================================================


def search_rotated_array(arr, target):


    low = 0
    high = len(arr) - 1


    while low <= high:


        mid = (low + high) // 2


        if arr[mid] == target:
            return mid


        # Left half is sorted
        if arr[low] <= arr[mid]:


            if arr[low] <= target < arr[mid]:
                high = mid - 1


            else:
                low = mid + 1


        # Right half is sorted
        else:


            if arr[mid] < target <= arr[high]:
                low = mid + 1


            else:
                high = mid - 1


    return -1




arr = [8, 10, 3, 5, 6]


target = 5


index = search_rotated_array(arr, target)


print("20. Element index:", index)