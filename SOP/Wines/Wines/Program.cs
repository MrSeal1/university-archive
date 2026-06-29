namespace Wines
{
    internal class Program
    {
        static void Main(string[] args)
        {
            Controller.CreateProducers(15,WineType.WHITE, 1);
            Controller.CreateProducers(15,WineType.RED, 1);
            Controller.CreateConsumers();
            Controller.StartThreads();
            Console.ReadLine();
        }
    }
}
