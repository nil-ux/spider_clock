#include<stdio.h>
#include<stdlib.h>
struct node {
    int data;
    struct node * link;
};
struct node *del_list(struct node *head){
    struct node *temp = head;
    while (temp != NULL){
        temp = temp ->link;
        free(head);
        head = temp;
    }
    return head;
}
int main(){
    struct node* head = malloc(sizeof (struct node));
    head ->data=45;
    head ->link = NULL;
     struct node* ptr  = malloc(sizeof (struct node));
    head ->data=98;
    head ->link = NULL;
    head ->link=ptr;
     ptr = malloc(sizeof (struct node));
    head ->data=3;
    head ->link = NULL;
    head ->link->link=ptr;
    head = del_list(head);
    if(head == NULL){
    printf("Linked list deleted succesfully");
    }
    return 0; 
}