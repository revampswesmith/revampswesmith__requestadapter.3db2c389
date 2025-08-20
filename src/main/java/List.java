import java.util.Iterator;

public class List<E> implements Iterable<E>{
    private E e1;
    private E e2;

    public List() {
        e1 = null;
        e2 = null;
    }

    public void clear() {
        e1 = null;
        e2 = null;
    }

    public int size() {
        if (e1 == null)
            return 0;
        if (e2 == null)
            return 1;
        return 2;
    }

    public void add(E e) {
        if (e1 == null) {
            e1 = e;
            return;
        }
        if (e1 != null && e2 == null) {
            e2 = e;
        }
    }

    public boolean obj_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof List))
            return false;
        List<E> olist = (List<E>) o;
        return obj_equals(olist.e1, e1) && obj_equals(olist.e2, e2);
    }


    public boolean contains(Object o) {
        if (e1 != null) {
            if (Utils.obj_equals(e1, o))
                return true;
        }
        if (e2 != null) {
            if (Utils.obj_equals(e2, o))
                return true;
        }
        return false;
    }

    public Object get(int i) {
        if (i > this.size() || i < 0) {
            return null;
        }
        if (i == 0)
            return e1;
        if (i == 1)
            return e2;
        return null;
    }

    public int indexOf(Object o) {
        if (e1 == null)
            return -1;
        if (e1.equals(o))
            return 0;
        if (e2 == null)
            return -1;
        if (e2.equals(o))
            return 1;
        return -1;
    }

    public Object remove(int i) {
        if (i >= this.size() || i < 0)
            return null;
        if (i == 0) {
            Object ret = e1;
            e1 = e2;
            e2 = null;
            return ret;
        }
        if (i == 1) {
            Object ret = e2;
            e2 = null;
            return ret;
        }
        return null;
    }

    public boolean remove(Object o) {
        if (e1 == null) {
            return false;
        }
        if (e1 == o) {
            e1 = e2;
            e2 = null;
            return true;
        }
        if (e2 == null)
            return false;
        if (e2 == o) {
            e2 = null;
            return true;
        }
        return false;
    }

    @Override
    public Iterator<E> iterator() {
        Iterator<E> it = new Iterator<E>() {

            private E cur = e1;

            @Override
            public boolean hasNext() {
                return cur != null;
            }

            @Override
            public E next() {
                E nxt = cur;
                if (cur == e1) {
                    cur = e2;
                } else if (cur == e2) {
                    cur = null;
                }
                return nxt;
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
        return it;
    }

}