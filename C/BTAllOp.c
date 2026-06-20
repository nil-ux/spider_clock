#include<stdio.h>
#include<stdlib.h>

struct node{
    int data; 
    struct node* left;
    struct node* right;
};
struct node * createNode(int d){
    struct node*newNode = (struct node*)malloc(sizeof(struct node));
    newNode->data=d;
    newNode->left=NULL;
    newNode->right=NULL;
    return newNode;
}

void inorder(struct node * root){
    //LNR

    if(root==NULL) return ;
    inorder(root->left);
    printf("%d ",root->data);
    inorder(root->right);

}

void preorder(struct node * root){
    //NLR

    if(root==NULL) return ;
    printf("%d ",root->data);
    preorder(root->left);
    preorder(root->right);
}

void postoder(struct node * root){
    //LRN

    if(root==NULL) return ;
    postoder(root->left);
    postoder(root->right);
    printf("%d ",root->data);
}
int main(){
    struct node * n1 = createNode(5);
    struct node * n2 = createNode(3);
    struct node * n3 = createNode(4);
    struct node * n4 = createNode(6);
    struct node * n5 = createNode(7);
    struct node * n6 = createNode(8);
    struct node * n7 = createNode(9);

    n1->left=n2;
    n1->right=n3;
    n2->left=n4;
    n2->right=n5;
    n3->left=n6;
    n3->right=n7;

    printf("In order: \n");
    inorder(n1);
    printf("\n");

     printf("pre order: \n");
    preorder(n1);
    printf("\n");

     printf("post order: \n");
    postoder(n1);
    printf("\n");

    return 0;
}