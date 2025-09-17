package com.ebac.recursividade;

public class ContadorDePassos {
  public ContadorDePassos(int n) {
    int quantidadeDePossib = calcularQntdDepossibilidades(n);
    System.out.println("Para subir " + n + " degraus tem " + quantidadeDePossib + " possibilidades.");
  }

  private int calcularQntdDepossibilidades(int n) {
    if (n < 2) {
      return 1;
    }
    if (n < 3) {
      return 2;
    }

    return calcularQntdDepossibilidades(n - 1) + calcularQntdDepossibilidades(n - 2);
  }
}
