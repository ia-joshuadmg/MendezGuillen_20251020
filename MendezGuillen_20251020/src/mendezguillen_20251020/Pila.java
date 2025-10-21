/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mendezguillen_20251020;

/**
 *
 * @author UFG
 */
public class Pila {
    
    private int[] elementos;
    private int cima;
    private int capacidad;
    
    public Pila(int tamano){
        
        
        this.capacidad = tamano;
        this.elementos = new int[this.capacidad];
        this.cima = -1;
    }
        
        
    public boolean estaVacia(){
        
        if(this.cima == -1){
            return true;
        }else{
            return false;
            
        }
    
    }
    
    //METODO PARA VERIFICAR SI LA ESTA LLENA, DE ESTA MANERA TOMAR LA DECISION
    public boolean estaLlena(){
     
        if(this.cima == (this.capacidad - 1) ){
            //EL VALOR DE LA CIMA ES IGUAL A LA CANTIDAD DE ELEMENTOS
            return true;
        }else{
            //EL VALOR DE LA CIMA ES DIFERENTE A LA CANTIDAD DE ELEMENTOS
            return false;
        }
    }
    
    //DEVUELVE EL VALOR DE LA CIMA, ES DECIR EL VALOR EL ULTIMO ELEMENTO QUE FUE
    //INSERTADO AL ARREGLO
    public int tamano(){
        return this.cima + 1;
        
    }
    
    //METODO PARA AGREGAR ELEMENTOS AL ARREGLO, ES DECIR A LA PILA
    //PRIMERO SE DEBE REALIZAR LA VARIFICACION DEL TAMAÑO DE LA PILA
    //UNA VEZ VERIFICADA SE PUEDE AGREGAR EL ELEMENTO AL ARREGLO
    public void push(int elemento){
        
        if(estaLlena()){
            System.out.println("La pila esta llena, no puede agregar el valor: "+elemento);
            //return;
        }else{
            this.cima++; //SE INCREMENTA EL VALOR DE LA CIMA
            this.elementos[this.cima] = elemento; //SE AGREGA EL NUEVO ELEMENTO AL ARREGLO (A LA PILA)
            System.out.println("El valor: "+elemento+"fue agregado a la pila");
        
        }
        
    }
    
        //METODO PARA EXTRAER UN ELEMENTO DE LA PILA(EL ULTIMO QUE HA SIDO INSERTADO AL ARREGLO)
        public int pop(){
            
            //SE VERIFICA QUE, LA PILA NO ESTÉ VACIA PARA PODER EXTRAER UN ELEMNTO
            if(estaVacia()){
                //SI ESTÁ VACÍA, POR LO TANTO, SE NOTIFICA AL USUARIO
            System.out.println("La pila esta vacia, no puede hacer la extraccion del elemento");
            return -1;
            }else{
                //SI HAY ELEMENTOS QUE EXTRAER, SE CREA UNA NUEVA VARIABLE
                //QUE ALMACENARÁ EL VALOR QUE SERÁ EXTRAIDO
                int elementoExtraido = this.elementos[this.cima];
                this.cima--; //SE RDUCE EL VALOR DE LA CIMA DEBIDO A QUE YA SE EXTRAJO UN ELEMENTO
                return elementoExtraido; //SE DEVUELVE AL USUARIO EL VALOR QUE FUE EXTRAIDO
            }
            
        }        

        //METODO PARA VERIFICAR EL ULTIMO VALOR INSERTADO, ES DECIR, VER EL VALOR
        //QUE SE PUEDE EXTRAER DE LA PILA
        
        public int peek(){
        
            //SE VERIFICA SI ESTÁ VACÍA
            if(estaVacia()){
                //SI ESTÁ VACÍA, SE MUESTRA MENSAJE AL USUARIO
                System.out.println("La pila esta vacia");
                //NO SE REALIZA NUNGUNA ACCION
                return -1;
            }else{
                //SE DEVUELVE AL USUARIO EL ULTIMO ELEMENTO QUE FUE INSERTADO
                //Y QUE ES EL PROXIMO ELEMENTO A SER EXTRAIDO
                return this.elementos[this.cima];
        
        }
    }
   
        //METODO PARA IMPRIMIR LOS VALORES QUE POSEE UNA PILA, ES DECIR,
        //IMPRIMIR TODOS LOS VALORES DEL ARREGLO
        
        public void mostrar(){
            
            //SE VERIFICA QUE LA PILA NO ESTÉ VACÍA
            if(estaVacia()){
                
                //SI ESTA VACÍA, NO SE REALIZA NADA
                System.out.println("La pila esta vacia");
            }else{
                //SE IMPRIME LA SALIDA AL USUARIO
                System.out.print("Contenido de la pila (desde la cima hasta la base de la pila)");
                //SE INICIA UNA ESTRUCCTURA CON CORCHETE "{"
                System.out.print("[");
            
                for (int i = this.cima; i >= 0; i--){
                    
                    //SE IMPRIME CADA VALOR EN SU POSICION CORRESPONDIENTE DE MANERA CONTÍNUA (SIN SALTOS DE LÍNEA)
                    System.out.print(this.elementos[i]);
                    //SE VERIFICA SI EL VALOR DE "i" ES MAYOR QUE CERO PARA PODER IMPRIMIR UN CARACTER
                    if(i > 0){
                        
                        System.out.print(","); //SE IMPRIME UNA COMA
                            
                        //SE CIERRA LA ESTRUCTURA DE CORCHETE PARA LA SALIDA DEL USUARIO FINAL
                        System.out.print("]");
                    }
                }
                
            }
        }
}

                
           
