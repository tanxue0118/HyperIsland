package p028k1;

import C.AbstractC0026n;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends r {
    public static boolean e0(Iterable iterable, Object obj) {
        int iIndexOf;
        i.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i2 = 0;
            for (Object obj2 : iterable) {
                if (i2 < 0) {
                    m.a0();
                    throw null;
                }
                if (i.a(obj, obj2)) {
                    iIndexOf = i2;
                } else {
                    i2++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static Object f0(Iterable iterable) {
        i.e(iterable, "<this>");
        if (iterable instanceof List) {
            return g0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object g0(List list) {
        i.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object h0(List list) {
        i.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object i0(int i2, List list) {
        i.e(list, "<this>");
        if (i2 < 0 || i2 >= list.size()) {
            return null;
        }
        return list.get(i2);
    }

    public static final void j0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, c cVar) {
        i.e(iterable, "<this>");
        i.e(charSequence, "separator");
        i.e(charSequence2, "prefix");
        i.e(charSequence3, "postfix");
        i.e(charSequence4, "truncated");
        sb.append(charSequence2);
        Iterator it = iterable.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i3++;
            if (i3 > 1) {
                sb.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (cVar != null) {
                sb.append((CharSequence) cVar.j(next));
            } else {
                if (next != null ? next instanceof CharSequence : true) {
                    sb.append((CharSequence) next);
                } else if (next instanceof Character) {
                    sb.append(((Character) next).charValue());
                } else {
                    sb.append((CharSequence) String.valueOf(next));
                }
            }
        }
        if (i2 >= 0 && i3 > i2) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static String k0(Iterable iterable, String str, String str2, String str3, c cVar, int i2) {
        if ((i2 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i2 & 2) != 0 ? "" : str2;
        String str6 = (i2 & 4) != 0 ? "" : str3;
        if ((i2 & 32) != 0) {
            cVar = null;
        }
        i.e(iterable, "<this>");
        i.e(str4, "separator");
        i.e(str5, "prefix");
        i.e(str6, "postfix");
        StringBuilder sb = new StringBuilder();
        j0(iterable, sb, str4, str5, str6, -1, "...", cVar);
        String string = sb.toString();
        i.d(string, "toString(...)");
        return string;
    }

    public static Object l0(List list) {
        i.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(m.X(list));
    }

    public static Object m0(List list) {
        i.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static ArrayList n0(Collection collection, List list) {
        i.e(collection, "<this>");
        ArrayList arrayList = new ArrayList(list.size() + collection.size());
        arrayList.addAll(collection);
        arrayList.addAll(list);
        return arrayList;
    }

    public static ArrayList o0(List list, Serializable serializable) {
        i.e(list, "<this>");
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(serializable);
        return arrayList;
    }

    public static Object p0(List list) {
        i.e(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static List q0(Iterable iterable, Comparator comparator) {
        ArrayList arrayListV0;
        i.e(iterable, "<this>");
        boolean z2 = iterable instanceof Collection;
        if (!z2) {
            if (z2) {
                arrayListV0 = v0((Collection) iterable);
            } else {
                ArrayList arrayList = new ArrayList();
                t0(iterable, arrayList);
                arrayListV0 = arrayList;
            }
            q.c0(arrayListV0, comparator);
            return arrayListV0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return u0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        i.e(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        i.d(listAsList, "asList(...)");
        return listAsList;
    }

    public static List r0(int i2, List list) {
        if (i2 < 0) {
            throw new IllegalArgumentException(AbstractC0026n.f("Requested element count ", i2, " is less than zero.").toString());
        }
        t tVar = t.f3712d;
        if (i2 == 0) {
            return tVar;
        }
        if (i2 >= list.size()) {
            return u0(list);
        }
        if (i2 == 1) {
            return p004b0.c.L(f0(list));
        }
        ArrayList arrayList = new ArrayList(i2);
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i3++;
            if (i3 == i2) {
                break;
            }
        }
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? arrayList : p004b0.c.L(arrayList.get(0));
        }
        return tVar;
    }

    public static List s0(int i2, List list) {
        if (i2 < 0) {
            throw new IllegalArgumentException(AbstractC0026n.f("Requested element count ", i2, " is less than zero.").toString());
        }
        if (i2 == 0) {
            return t.f3712d;
        }
        int size = list.size();
        if (i2 >= size) {
            return u0(list);
        }
        if (i2 == 1) {
            return p004b0.c.L(l0(list));
        }
        ArrayList arrayList = new ArrayList(i2);
        if (list instanceof RandomAccess) {
            for (int i3 = size - i2; i3 < size; i3++) {
                arrayList.add(list.get(i3));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i2);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static final void t0(Iterable iterable, AbstractCollection abstractCollection) {
        i.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static List u0(Iterable iterable) {
        ArrayList arrayListV0;
        i.e(iterable, "<this>");
        boolean z2 = iterable instanceof Collection;
        t tVar = t.f3712d;
        if (z2) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return tVar;
            }
            if (size != 1) {
                return v0(collection);
            }
            return p004b0.c.L(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        if (z2) {
            arrayListV0 = v0((Collection) iterable);
        } else {
            ArrayList arrayList = new ArrayList();
            t0(iterable, arrayList);
            arrayListV0 = arrayList;
        }
        int size2 = arrayListV0.size();
        if (size2 != 0) {
            return size2 != 1 ? arrayListV0 : p004b0.c.L(arrayListV0.get(0));
        }
        return tVar;
    }

    public static ArrayList v0(Collection collection) {
        i.e(collection, "<this>");
        return new ArrayList(collection);
    }
}
