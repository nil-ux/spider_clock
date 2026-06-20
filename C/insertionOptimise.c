#include<stdio.h>
#include<stdlib.h>
struct node{
    int data;
    struct node *link;
};
struct node * add_at_end (struct node*head, int data){
    struct node *temp = malloc(sizeof(struct node));
    temp ->data = data;
    temp ->link = NULL;
    head ->link = temp;
    return temp;
}


int main(){
    struct node *head = malloc (sizeof(struct node));
    head ->data =45;
    head ->link = NULL;
    struct node *ptr =head;
    ptr = add_at_end(ptr,98);
    ptr = add_at_end(ptr,3);
    ptr = add_at_end(ptr,67);
    ptr = head;
    while (ptr !=NULL){
        printf("%d ",ptr ->data);
        ptr = ptr->link;
    }

   add_at_end(head,67);
    struct node *temp;
    while (head != NULL) {
        temp = head;
        head = head->link;
        free(temp);
    }
    return 0;
}