#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node*link;
};
struct node*del_first(struct node *head){
    if(head==NULL)
        printf("List is empty");
    else{
        struct node *temp = head;
        head = head->link;
        free(temp);
        return temp;
    }
}
int main(){
   struct node *head = malloc(sizeof(struct node));
    head ->data =45;
    head->link = NULL;
    struct node *ptr = malloc(sizeof(struct node));
    ptr ->data = 98;
    ptr ->link =NULL;
    head -> link = ptr;
    ptr = malloc(sizeof(struct node));
    ptr->data=3;
    ptr->link=NULL;
    head->link->link=ptr;
    head = del_first(head);
    ptr =  head;
    while(ptr !=NULL)
    {
        printf("%d ",ptr->data);
        ptr = ptr ->link;
    }
    return 0;
    
}