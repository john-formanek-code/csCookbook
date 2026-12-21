
---
```
void OutputFileToConsole(string filePath)
{
    try
    {
        using (StreamReader reader = new StreamReader(filePath))
        {
            string line;
            while (reader.EndOfStream)
            {
                line = reader.ReadLine();
                Console.WriteLine(line);
            }
        }
    }
    catch (Exception ex)
    {
        Console.WriteLine($"Error reading file: {ex.Message}");
    }
}

string[] ReadFromFile(string filePath)
{
    return File.ReadAllLines(filePath);    
}
void WriteToFile(string filePath, string content,bool append = false)
{
    try
    {
        using (StreamWriter writer = new StreamWriter(filePath, append))
        {
            writer.WriteLine(content);
        }
    }
    catch (Exception ex)
    {
        Console.WriteLine($"Error writing to file: {ex.Message}");
    }
}
```
---