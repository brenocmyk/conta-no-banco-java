public class Main {
 public static void main(String[] args) {

  ContaBanco c1 = new ContaBanco();

  c1.setNumConta(1111);
  c1.setDono("Breno");
  c1.setTipo("cc");

  c1.abrirConta();
  c1.estadoAtual();

  ContaBanco c2 = new ContaBanco();
  System.out.printf("---------------");
  c2.setNumConta(2222);
  c2.setDono("Beatriz");
  c2.setTipo("cp");
  c2.abrirConta();
  c2.estadoAtual();
 }
}