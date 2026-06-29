namespace ConsoleApp1
{
    internal class Program
    {
        static void Main(string[] args)
        {
            IPortaSzolgaltatas ajto = new Ajto();
            Portas portas = new Portas(ajto);

            for (int i = 0; i < 30; i++)
            {
                portas.VendegErkezik();
            }
        }
    }
}
