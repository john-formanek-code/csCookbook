# Quick Sort
---
```
public int[] SortArray(int[] array, int leftIndex, int rightIndex)
{
    var i = leftIndex;
    var j = rightIndex;
    var pivot = array[leftIndex];
    while (i <= j)
    {
        while (array[i] < pivot)
        {
            i++;
        }
        
        while (array[j] > pivot)
        {
            j--;
        }
        if (i <= j)
        {
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
            i++;
            j--;
        }
    }
    
    if (leftIndex < j)
        SortArray(array, leftIndex, j);
    if (i < rightIndex)
        SortArray(array, i, rightIndex);
    return array;
}
```
---
# Insert sort
---
```
public int[] SortArray(int[] array, int length)
{
    for (int i = 1; i < length; i++)
    {
        var key = array[i];
        var flag = 0;

        for (int j = i - 1; j >= 0 && flag != 1;)
        {
            if (key < array[j])
            {
                array[j + 1] = array[j];
                j--;
                array[j + 1] = key;
            }
            else flag = 1;
        }
    }

    return array;
}
```
---
# Select sort
---
```
public int[] SortArray()
{
    var arrayLength = NumArray.Length;

    for (int i = 0; i < arrayLength - 1; i++)
    {
        var smallestVal = i;

        for (int j = i + 1; j < arrayLength; j++)
        {
            if (NumArray[j] < NumArray[smallestVal])
            {
                smallestVal = j;
            }
        }

        var tempVar = NumArray[smallestVal];
        NumArray[smallestVal] = NumArray[i];
        NumArray[i] = tempVar;
    }
    return NumArray;
}
```
---
# Bubble Sort
---
```
public int[] SortArray() 
{
    var n = NumArray.Length;

    for (int i = 0; i < n - 1; i++)
        for (int j = 0; j < n - i - 1; j++)
            if (NumArray[j] > NumArray[j + 1])
            {
                var tempVar = NumArray[j];
                NumArray[j] = NumArray[j + 1];
                NumArray[j + 1] = tempVar;
            }

    return NumArray;
}
```
---
# Binary search
---
```
public int BinarySearch(int[] arr, int x)
    {
        int low = 0, high = arr.Length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == x)
                return mid;

            if (arr[mid] < x)
                low = mid + 1;

            else
                high = mid - 1;
        }
        return -1;
    }
```
---