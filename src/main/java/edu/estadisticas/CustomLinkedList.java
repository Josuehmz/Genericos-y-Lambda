package edu.estadisticas;

import java.util.*;

/**
 * Implementación personalizada de una LinkedList que es compatible con la API de Collections de Java.
 * Esta implementación utiliza nodos con punteros para mantener una estructura de lista enlazada.
 * 
 * @param <E> el tipo de elementos que almacena esta lista
 * @author Josué
 * @version 1.0
 */
public class CustomLinkedList<E> implements List<E> {
    

    private static class Node<E> {
        E data;
        Node<E> next;
        Node<E> prev;
        
        Node(E data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    
    private Node<E> head;
    private Node<E> tail;
    private int size;
    
    /**
     * Construye una lista enlazada vacía.
     */
    public CustomLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    
    /**
     * Construye una lista enlazada que contiene los elementos de la colección especificada.
     * Los elementos se agregan en el orden que los devuelve el iterador de la colección.
     * 
     * @param c colección cuyos elementos van a ser colocados en esta lista
     * @throws NullPointerException si la colección especificada es null
     */
    public CustomLinkedList(Collection<? extends E> c) {
        this();
        addAll(c);
    }
    
    @Override
    public int size() {
        return size;
    }
    
    @Override
    public boolean isEmpty() {
        return size == 0;
    }
    
    @Override
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }
    
    @Override
    public Iterator<E> iterator() {
        return new LinkedListIterator();
    }
    

    private class LinkedListIterator implements Iterator<E> {
        private Node<E> current = head;
        private Node<E> lastReturned = null;
        
        @Override
        public boolean hasNext() {
            return current != null;
        }
        
        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            lastReturned = current;
            current = current.next;
            return lastReturned.data;
        }
        
        @Override
        public void remove() {
            if (lastReturned == null) {
                throw new IllegalStateException();
            }
            CustomLinkedList.this.removeNode(lastReturned);
            lastReturned = null;
        }
    }
    
    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        int i = 0;
        for (Node<E> current = head; current != null; current = current.next) {
            result[i++] = current.data;
        }
        return result;
    }
    
    @SuppressWarnings("unchecked")
    @Override
    public <T> T[] toArray(T[] a) {
        if (a.length < size) {
            a = (T[]) java.lang.reflect.Array.newInstance(
                a.getClass().getComponentType(), size);
        }
        int i = 0;
        Object[] result = a;
        for (Node<E> current = head; current != null; current = current.next) {
            result[i++] = current.data;
        }
        if (a.length > size) {
            a[size] = null;
        }
        return a;
    }
    
    @Override
    public boolean add(E e) {
        addLast(e);
        return true;
    }
    
    /**
     * Agrega un elemento al final de la lista.
     * Operación O(1) gracias al puntero tail.
     * 
     * @param e el elemento a agregar
     */
    public void addLast(E e) {
        Node<E> newNode = new Node<>(e);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }
    
    /**
     * Agrega un elemento al inicio de la lista.
     * Operación O(1) gracias al puntero head.
     * 
     * @param e el elemento a agregar
     */
    public void addFirst(E e) {
        Node<E> newNode = new Node<>(e);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }
    
    @Override
    public boolean remove(Object o) {
        Node<E> current = head;
        while (current != null) {
            if (Objects.equals(current.data, o)) {
                removeNode(current);
                return true;
            }
            current = current.next;
        }
        return false;
    }
    
    /**
     * Elimina un nodo específico de la lista.
     * Método auxiliar que mantiene la integridad de los enlaces.
     * 
     * @param node el nodo a eliminar
     */
    private void removeNode(Node<E> node) {
        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next;
        }
        
        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }
        
        size--;
    }
    
    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object o : c) {
            if (!contains(o)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean modified = false;
        for (E e : c) {
            add(e);
            modified = true;
        }
        return modified;
    }
    
    @Override
    public boolean addAll(int index, Collection<? extends E> c) {
        checkPositionIndex(index);
        boolean modified = false;
        for (E e : c) {
            add(index++, e);
            modified = true;
        }
        return modified;
    }
    
    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }
    
    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modified = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (!c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }
    
    @Override
    public void clear() {
        head = tail = null;
        size = 0;
    }
    
    @Override
    public E get(int index) {
        checkElementIndex(index);
        return getNode(index).data;
    }
    
    /**
     * Obtiene el nodo en el índice especificado.
     * Optimizado para recorrer desde el extremo más cercano (head o tail).
     * 
     * @param index índice del nodo a obtener
     * @return el nodo en la posición especificada
     */
    private Node<E> getNode(int index) {
        if (index < size / 2) {
            Node<E> current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            return current;
        } else {
            Node<E> current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
            return current;
        }
    }
    
    @Override
    public E set(int index, E element) {
        checkElementIndex(index);
        Node<E> node = getNode(index);
        E oldValue = node.data;
        node.data = element;
        return oldValue;
    }
    
    @Override
    public void add(int index, E element) {
        checkPositionIndex(index);
        
        if (index == size) {
            addLast(element);
        } else if (index == 0) {
            addFirst(element);
        } else {
            Node<E> next = getNode(index);
            Node<E> prev = next.prev;
            Node<E> newNode = new Node<>(element);
            
            newNode.next = next;
            newNode.prev = prev;
            next.prev = newNode;
            prev.next = newNode;
            size++;
        }
    }
    
    @Override
    public E remove(int index) {
        checkElementIndex(index);
        Node<E> node = getNode(index);
        E data = node.data;
        removeNode(node);
        return data;
    }
    
    @Override
    public int indexOf(Object o) {
        int index = 0;
        for (Node<E> current = head; current != null; current = current.next) {
            if (Objects.equals(current.data, o)) {
                return index;
            }
            index++;
        }
        return -1;
    }
    
    @Override
    public int lastIndexOf(Object o) {
        int index = size - 1;
        for (Node<E> current = tail; current != null; current = current.prev) {
            if (Objects.equals(current.data, o)) {
                return index;
            }
            index--;
        }
        return -1;
    }
    
    @Override
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }
    
    @Override
    public ListIterator<E> listIterator(int index) {
        checkPositionIndex(index);
        return new LinkedListListIterator(index);
    }
    

    private class LinkedListListIterator implements ListIterator<E> {
        private Node<E> lastReturned = null;
        private Node<E> next;
        private int nextIndex;
        
        LinkedListListIterator(int index) {
            next = (index == size) ? null : getNode(index);
            nextIndex = index;
        }
        
        @Override
        public boolean hasNext() {
            return nextIndex < size;
        }
        
        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            lastReturned = next;
            next = next.next;
            nextIndex++;
            return lastReturned.data;
        }
        
        @Override
        public boolean hasPrevious() {
            return nextIndex > 0;
        }
        
        @Override
        public E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            lastReturned = next = (next == null) ? tail : next.prev;
            nextIndex--;
            return lastReturned.data;
        }
        
        @Override
        public int nextIndex() {
            return nextIndex;
        }
        
        @Override
        public int previousIndex() {
            return nextIndex - 1;
        }
        
        @Override
        public void remove() {
            if (lastReturned == null) {
                throw new IllegalStateException();
            }
            Node<E> lastNext = lastReturned.next;
            CustomLinkedList.this.removeNode(lastReturned);
            if (next == lastReturned) {
                next = lastNext;
            } else {
                nextIndex--;
            }
            lastReturned = null;
        }
        
        @Override
        public void set(E e) {
            if (lastReturned == null) {
                throw new IllegalStateException();
            }
            lastReturned.data = e;
        }
        
        @Override
        public void add(E e) {
            lastReturned = null;
            if (next == null) {
                addLast(e);
            } else {
                Node<E> pred = next.prev;
                Node<E> newNode = new Node<>(e);
                newNode.next = next;
                newNode.prev = pred;
                next.prev = newNode;
                if (pred == null) {
                    head = newNode;
                } else {
                    pred.next = newNode;
                }
                size++;
            }
            nextIndex++;
        }
    }
    
    @Override
    public List<E> subList(int fromIndex, int toIndex) {
        checkRangeIndex(fromIndex, toIndex);
        List<E> subList = new CustomLinkedList<>();
        Node<E> current = getNode(fromIndex);
        for (int i = fromIndex; i < toIndex; i++) {
            subList.add(current.data);
            current = current.next;
        }
        return subList;
    }
    
    /**
     * Verifica que un índice sea válido para acceder a un elemento existente.
     * Rango válido: [0, size).
     * 
     * @param index índice a verificar
     * @throws IndexOutOfBoundsException si el índice está fuera de rango
     */
    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }
    
    /**
     * Verifica que un índice sea válido para inserción.
     * Rango válido: [0, size].
     * 
     * @param index índice a verificar
     * @throws IndexOutOfBoundsException si el índice está fuera de rango
     */
    private void checkPositionIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }
    
    /**
     * Verifica que un rango de índices sea válido para operaciones de sublista.
     * 
     * @param fromIndex índice inicial (inclusivo)
     * @param toIndex índice final (exclusivo)
     * @throws IndexOutOfBoundsException si el rango es inválido
     */
    private void checkRangeIndex(int fromIndex, int toIndex) {
        if (fromIndex < 0 || toIndex > size || fromIndex > toIndex) {
            throw new IndexOutOfBoundsException(
                "fromIndex: " + fromIndex + ", toIndex: " + toIndex + ", size: " + size);
        }
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        boolean first = true;
        for (E element : this) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(element);
            first = false;
        }
        sb.append("]");
        return sb.toString();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof List)) return false;
        
        ListIterator<E> e1 = listIterator();
        ListIterator<?> e2 = ((List<?>) o).listIterator();
        while (e1.hasNext() && e2.hasNext()) {
            E o1 = e1.next();
            Object o2 = e2.next();
            if (!Objects.equals(o1, o2)) {
                return false;
            }
        }
        return !(e1.hasNext() || e2.hasNext());
    }
    
    @Override
    public int hashCode() {
        int hashCode = 1;
        for (E e : this) {
            hashCode = 31 * hashCode + (e == null ? 0 : e.hashCode());
        }
        return hashCode;
    }
}
