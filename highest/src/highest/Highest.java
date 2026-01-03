/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package highest;

/**
 *
 * @author Nitish Deogam
 */
public class Highest {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
        root z=new root();
        z.a=1;
        z.b=2;
        z.c=3;
        System.out.println(z.greater());
    }
    
}
class root
{
    int a,b,c;
    int greater()
    {
        if(a>b&&a>c)
            return (a);
        else if(b>a&&b>c)
            return (b);
        else if(c>a&&c>b)
            return (c);
    }
}