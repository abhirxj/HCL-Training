package org.example;
class MyClass<T>{
    T anyVar;
    MyClass(T anyVar) {
        this.anyVar = anyVar;
    }

    public T result(){
        return anyVar;
    }
}


public class GenericClasses {
    public static void main(String[] args) {
        MyClass mc = new MyClass(12234);
        System.out.println(mc.result());

    }
}