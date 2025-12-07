
package ConversorDeMoedas;

public enum Moeda {
    REAL(1.0) , DOLAR(5.50) , EURO(6.0) ;

    private Moeda(double valorBase) {
        this.valorBase = valorBase;
    }
    
    
    private double valorBase;

    public double getValorBase() {
        return valorBase;
    }

    public void setValorBase(double valorBase) {
        this.valorBase = valorBase;
    }

    
    
    public   double converterRealDolar(double valor){
        return  valor / DOLAR.valorBase ;
    }
    public   double converterRealEuro(double valor){
        return  valor / EURO.valorBase ;
    }
    public   double converterDolarReal(double valor){
        return  valor * DOLAR.getValorBase() ;
    }
    public   double converterDolarEuro(double valor){
        
        return  (converterDolarReal(valor))/EURO.getValorBase() ;
    }
    public   double converterEuroReal(double valor){
        return  valor * EURO.getValorBase();
    }
    public   double converterEuroDolar(double valor){
        return  converterEuroReal(valor) / DOLAR.getValorBase();
    }
}
