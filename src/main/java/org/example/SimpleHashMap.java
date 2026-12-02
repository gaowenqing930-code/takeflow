package org.example;

import java.util.HashMap;
import java.util.Map;

public class SimpleHashMap <K,V> {
    //内部静态类
    static class Entry<K,V>{
        final K key;
        V value;
        Entry<K,V> next;
        public Entry(K key,V value, Entry<K,V> next){
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
    private Entry<K,V>[] table ;
    private int size ;
    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;
    public SimpleHashMap() {
        table= new Entry[DEFAULT_CAPACITY];
    }
    private int hash(K key){
        if (key == null){
            return 0;
        }
        return key.hashCode() % DEFAULT_CAPACITY;
    }
    public void resize(){
        Entry<K,V>[] oldTable = table;
        int newCapacity = oldTable.length*2;
        table = new Entry[newCapacity];
        for(Entry<K,V> entry: oldTable){
            while(entry!=null){
                Entry<K,V> next = entry.next;
                put(entry.key, entry.value);
                entry=next;
            }
        }

    }
    public V put(K key,V value){
        if (size>table.length*DEFAULT_LOAD_FACTOR){
            resize();
        }
        int index = hash(key);
        Entry<K,V> head = table[index];
        for(Entry<K,V> e=head; e!=null; e=e.next){
            if(e.key.equals(key)){
                V oldValue = e.value;
                e.value = value;
                return oldValue;
            }
        }
        table[index]=new Entry<K,V>(key,value,head);
        size++;
        return null;
    }
    public V get(K key){
        int index = hash(key);
        Entry<K,V> head = table[index];
        for(Entry<K,V> e=head; e!=null; e=e.next){
            if(e.key.equals(key)){
                return e.value;
            }
        }
        return null;
    }
    public int size(){
        return size;
    }
}
