/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package C;

/**
 *
 * @author Nitish Deogam
 */
class A
{
int area(int a,int b,int c)
{return(2*(a*b)+2*(b*c)+a*c);}
}
class B extends A
{
    int vol()
    {return(area(3,2,6)*/1000);}
            }
public class C extends B
{
int cost()
{return(vol*300*1000);}
public static void main(String [] args)
{
    C a=new C();
   
}        
}

