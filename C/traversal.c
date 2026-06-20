#include<stdio.h>
int main(){
    int a[50],size,i;
    printf("Enter size of array:");
    scanf("%d",&size);
    printf("Enetr element of array:");
    for(int i=0;i<size;i++){
        scanf("%d",&a[i]);
    }
    printf("Element in array are:");
    for(int i=0;i<size;i++){
        printf("%d ",a[i]);
    }
    return 0;
}