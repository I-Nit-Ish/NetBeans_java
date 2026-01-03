/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package simple;

import java.io.PrintStream;

/**
 *
 * @author Nitish Deogam
 */

public class Simple 
{

    public static void main(String args []) 
    {
        // TODO code application logic here
        root z=new root();
        z.a=10;
        z.b=11;
        System.out.println(z.add());
    }
}
class root
{
int a,b;
int add()
{
    return(a+b);
}    
}
