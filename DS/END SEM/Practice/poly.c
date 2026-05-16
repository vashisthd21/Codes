#include<stdio.h>
typedef struct poly{
	int coeff,exp;
}poly;
void input(poly p[50],int terms){
	int i = 0;
	for(i=0;i<terms;i++){
		printf("Enter Exponent : ");
		scanf("%d",&p[i].exp);
		printf("Enter Coefficient : ");
		scanf("%d",&p[i].coeff);
	}
}
int addPoly(poly poly1[50],poly poly2[50],int terms1,int terms2,poly poly3[100]){
	int i=0,j=0,k=0;
	while(i<terms1 && j<terms2){
		if(poly1[i].exp == poly2[j].exp){
			poly3[k].exp = poly1[i].exp;
			poly3[k].coeff = poly1[i].coeff + poly2[j].coeff;
			i++,j++,k++;
		}
		else if(poly1[i].exp > poly2[j].exp){
			poly3[k].exp = poly1[i].exp;
			poly3[k].coeff = poly1[i].coeff;
			i++,k++;
		}
		else{
			poly3[k].exp = poly2[j].exp;
			poly3[k].coeff = poly2[j].coeff;
			j++,k++;
		}
	}
	while(i < terms1){
		poly3[k].exp = poly1[i].exp;
			poly3[k].coeff = poly1[i].coeff;
			i++,k++;
	}
	while(j < terms2){
		poly3[k].exp = poly2[j].exp;
			poly3[k].coeff = poly2[j].coeff;
			j++,k++;
	}
	return k;
}
void display(poly p[50],int terms){
	int i;

    for (i = 0; i < terms; i++) {
        printf("%dx^%d", p[i].coeff, p[i].exp);

        if (i < terms - 1) {
            printf(" + ");
        }
    }

    printf("\n");
}
int main(){
	poly poly1[50];
	poly poly2[50];
	poly poly3[100];	
	int terms1,terms2;
	printf("Enter the no . of terms in polynomial 1 : ");
	scanf("%d",&terms1);
	printf("Enter the value for polynomial 1 ....\n");
	input(poly1,terms1);
	printf("Enter the no . of terms in polynomial 2 : ");
	scanf("%d",&terms2);
	printf("Enter the value for polynomial 2 ....\n");
	input(poly2,terms2);
	int terms3;
	terms3 = addPoly(poly1,poly2,terms1,terms2,poly3);
	printf("Polynomial after addition is : ");
	display(poly3,terms3);
	return 0;
	
}
