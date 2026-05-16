#include<stdio.h>
#include<math.h>
void roots(float a,float b,float c){
    float discriminant= ((b*b)-4*a*c);
    if(discriminant>0){
        printf("Roots of this equation are real and distinct\n");
        float root1 = -b/2*a +sqrt(discriminant)/2*a;
        float root2 = -b/2*a -sqrt(discriminant)/2*a;
        printf("Roots are:- %.2f , %.2f \n",root1,root2);
    }
    else if(discriminant==0){
        printf("Roots of this equation are real and equal\n");
        float root1= -b/2*a;
        printf("Roots are:- %.2f , %.2f \n",root1,root1);
    }
    else if(discriminant<0){
        printf("Roots of this equation are imaginary..\n");
        float r1= -b/2*a;
        float r2= sqrt(-discriminant)/2*a;
        printf("Roots are:- %.2f +i %.2f, %.2f -i %.2f \n",r1,r2,r1,r2);
    }
    else 
    printf("Your input data has some error \n");
}
int main (){
    float a,b,c;
    printf("Enter value of 'a','b','c' as the required equation is ax^2 +bx +c...\n");
    scanf("%f %f %f",&a,&b,&c);
    roots(a,b,c);
    return 0;
}
// roots of quadratic equation (Previous try )
/*#include<stdio.h> 
#include<math.h>
int roots(int a,int b,int c){
    float root1 ,root2 ;
    if ((b*b)-(4*a*c)>=0){
        printf("Roots are real and distinct \n");
        float r = sqrt((b*b)-(4*a*c));
        root1 = -b/2*a +r/2*a;
        root2 = -b/2*a -r/2*a;
        printf ("The first root is %.5f \n The second root is %.5f ",root1,root2);
    }
    else if((b*b)-(4*a*c)==0){
        printf("Roots are real and equal \n");
        // float r = sqrt((b*b)-(4*a*c));
        root1 = -b/2*a;
        root2 = -b/2*a;
        printf ("The first root is %.5f \n The second root is %.5f ",root1,root2);
    } 
    else if((b*b)-(4*a*c)<0){
        printf("Roots are imaginary \n");
        float r = sqrt(-(b*b)+(4*a*c));
        float r1,r2;
        root1 = -(b/2*a) ;
        r1= r/2*a;
        root2 = -(b/2*a) ;
        r2= -r/2*a;
        printf ("The first root is %.5f +i(%.5f) \n The second root is %.5f +i(%.5f) ",root1,r1,root2,r2);
    }
    else 
    printf("There may be some errors in ur input \n");
   return 1;  
}
int main(){
    int a,b,c;
    printf("enter the values for coefficients a,b & c respectively\n");
    scanf("%d %d %d",&a,&b,&c);
    printf("Your quad eq. is %dx^2+ %dx +%d \n",a,b,c);
    roots(a,b,c);
    return 1;
}  */