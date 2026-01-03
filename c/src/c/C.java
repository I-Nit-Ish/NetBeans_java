/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package c;

/**
 *
 * @author Nitish Deogam
 */
public class C {

    class A
    {
  void cal(int a,int b)
  {system.out.println(a+b);}
    }
  class B extends A
  {
  void cal(int a,int b)
  {system.out.println(a*b);}
  }
    public static void main(String[] args) {
        A x=new A();
        B y=new B();
        x.cal=(2,3);
        y.cal=(4,4);
    }
    
}
