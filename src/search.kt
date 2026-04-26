fun search(list: List<Int>, value: Int): Int {
    return list.indexOf(value)
}

fun search1(list: List<Int>, value: Int): Int {
    for (i in list.indices) {
        if (list[i] == value) return i
    }
    return -1
}

fun searchAll(list: List<Int>, value: Int): List<Int> {
    return list.mapIndexedNotNull { index, v ->
        if (v == value) index else null
    }
}

fun binarySearch(list: List<Int>, value: Int): Int {
    var left = 0
    var right = list.size - 1

    while (left <= right) {
        val mid = (left + right) / 2

        when {
            list[mid] == value -> return mid
            list[mid] < value -> left = mid + 1
            else -> right = mid - 1
        }
    }
    return -1
}

fun binarySearchRecursive(
    list: List<Int>,
    value: Int,
    left: Int = 0,
    right: Int = list.size - 1
): Int {
    if (left > right) return -1

    val mid = left + (right - left) / 2

    return when {
        list[mid] == value -> mid
        list[mid] < value -> binarySearchRecursive(list, value, mid + 1, right)
        else -> binarySearchRecursive(list, value, left, mid - 1)
    }
}