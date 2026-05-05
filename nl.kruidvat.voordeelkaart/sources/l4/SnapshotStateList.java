package l4;

import android.os.Parcel;
import android.os.Parcelable;
import c4.e;
import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.C3828f3;
import kotlin.Metadata;
import l4.SnapshotStateList;

/* JADX INFO: renamed from: l4.u, reason: from toString */
/* JADX INFO: compiled from: SnapshotStateList.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010+\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 R*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00060\u0005j\u0002`\u0006:\u0001RB\u0017\b\u0000\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nB\t\b\u0016¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\"\u0010#J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b'\u0010!J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(H\u0016¢\u0006\u0004\b)\u0010*J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b)\u0010+J%\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001cH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b3\u0010\u0017J\u001f\u00103\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b3\u00104J%\u00105\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b5\u00106J\u001d\u00105\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b5\u0010\u001bJ\u000f\u00107\u001a\u00020\u000eH\u0016¢\u0006\u0004\b7\u0010\u000bJ\u0017\u00108\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b8\u0010\u0017J\u001d\u00109\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b9\u0010\u001bJ\u0017\u0010:\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b:\u0010\u001fJ\u001d\u0010;\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b;\u0010\u001bJ \u0010<\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001c¢\u0006\u0004\b>\u0010?J-\u0010B\u001a\u00020\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010@\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\u001cH\u0000¢\u0006\u0004\bB\u0010CJ\u001f\u0010G\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020\u001cH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u001cH\u0016¢\u0006\u0004\bI\u0010JR$\u0010O\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010J¨\u0006S"}, d2 = {"Ll4/u;", "T", "Landroid/os/Parcelable;", "Ll4/i0;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lc4/e;", "persistentList", "<init>", "(Lc4/e;)V", "()V", "Ll4/k0;", "value", "Ll30/j0;", "Q", "(Ll4/k0;)V", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()Ljava/util/List;", "element", "", "contains", "(Ljava/lang/Object;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "", "index", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "add", "(ILjava/lang/Object;)V", "addAll", "(ILjava/util/Collection;)Z", "clear", "remove", "removeAll", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "I", "(II)V", "start", "end", "K", "(Ljava/util/Collection;II)I", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "Ll4/k0;", "C", "()Ll4/k0;", "firstStateRecord", m20.a.f49006c, "size", "b", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class SnapshotStateList<T> implements Parcelable, i0, List<T>, RandomAccess, a40.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private k0 firstStateRecord;
    public static final Parcelable.Creator<SnapshotStateList<Object>> CREATOR = new a();

    /* JADX INFO: renamed from: l4.u$a */
    /* JADX INFO: compiled from: SnapshotStateList.android.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001J)\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"l4/u$a", "Landroid/os/Parcelable$ClassLoaderCreator;", "Ll4/u;", "", "Landroid/os/Parcel;", "parcel", "Ljava/lang/ClassLoader;", "loader", "c", "(Landroid/os/Parcel;Ljava/lang/ClassLoader;)Ll4/u;", "b", "(Landroid/os/Parcel;)Ll4/u;", "", "size", "", "e", "(I)[Ll4/u;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.ClassLoaderCreator<SnapshotStateList<Object>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object d(Parcel parcel, ClassLoader classLoader, int i11) {
            return parcel.readValue(classLoader);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SnapshotStateList<Object> createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public SnapshotStateList<Object> createFromParcel(final Parcel parcel, final ClassLoader loader) {
            if (loader == null) {
                loader = a.class.getClassLoader();
            }
            return v.a(parcel.readInt(), new z30.l() { // from class: l4.t
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return SnapshotStateList.a.d(parcel, loader, ((Integer) obj).intValue());
                }
            });
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public SnapshotStateList<Object>[] newArray(int size) {
            return new SnapshotStateList[size];
        }
    }

    public SnapshotStateList(c4.e<? extends T> eVar) {
        this.firstStateRecord = v.l(this, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(int i11, Collection collection, List list) {
        return list.addAll(i11, collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(Collection collection, List list) {
        return list.retainAll(collection);
    }

    @Override // l4.i0
    /* JADX INFO: renamed from: C, reason: from getter */
    public k0 getFirstStateRecord() {
        return this.firstStateRecord;
    }

    public int D() {
        return v.g(this).j().size();
    }

    public T H(int index) {
        int iK;
        c4.e<T> eVarJ;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zF;
        T t11 = get(index);
        do {
            synchronized (v.f45880a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                d0 d0Var = (d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord);
                iK = d0Var.getModification();
                eVarJ = d0Var.j();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(eVarJ);
            c4.e<T> eVarE = eVarJ.E(index);
            if (kotlin.jvm.internal.s.e(eVarE, eVarJ)) {
                return t11;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            d0 d0Var2 = (d0) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zF = v.f((d0) androidx.compose.runtime.snapshots.j.n0(d0Var2, this, gVarC), iK, eVarE, true);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zF);
        return t11;
    }

    public final void I(int fromIndex, int toIndex) {
        int iK;
        c4.e<T> eVarJ;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zF;
        do {
            synchronized (v.f45880a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                d0 d0Var = (d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord);
                iK = d0Var.getModification();
                eVarJ = d0Var.j();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(eVarJ);
            e.a<T> aVarBuilder = eVarJ.builder();
            aVarBuilder.subList(fromIndex, toIndex).clear();
            c4.e<T> eVarBuild = aVarBuilder.build();
            if (kotlin.jvm.internal.s.e(eVarBuild, eVarJ)) {
                return;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            d0 d0Var2 = (d0) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zF = v.f((d0) androidx.compose.runtime.snapshots.j.n0(d0Var2, this, gVarC), iK, eVarBuild, true);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zF);
    }

    public final int K(Collection<? extends T> elements, int start, int end) {
        int iK;
        c4.e<T> eVarJ;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zF;
        int size = size();
        do {
            synchronized (v.f45880a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                d0 d0Var = (d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord);
                iK = d0Var.getModification();
                eVarJ = d0Var.j();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(eVarJ);
            e.a<T> aVarBuilder = eVarJ.builder();
            aVarBuilder.subList(start, end).retainAll(elements);
            c4.e<T> eVarBuild = aVarBuilder.build();
            if (kotlin.jvm.internal.s.e(eVarBuild, eVarJ)) {
                break;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            d0 d0Var2 = (d0) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zF = v.f((d0) androidx.compose.runtime.snapshots.j.n0(d0Var2, this, gVarC), iK, eVarBuild, true);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zF);
        return size - size();
    }

    public final List<T> L() {
        return v.g(this).j();
    }

    @Override // l4.i0
    public void Q(k0 value) {
        value.h(getFirstStateRecord());
        kotlin.jvm.internal.s.g(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        this.firstStateRecord = (d0) value;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T element) {
        int iK;
        c4.e<T> eVarJ;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zF;
        do {
            synchronized (v.f45880a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                d0 d0Var = (d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord);
                iK = d0Var.getModification();
                eVarJ = d0Var.j();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(eVarJ);
            c4.e<T> eVarAdd = eVarJ.add(element);
            if (kotlin.jvm.internal.s.e(eVarAdd, eVarJ)) {
                return false;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            d0 d0Var2 = (d0) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zF = v.f((d0) androidx.compose.runtime.snapshots.j.n0(d0Var2, this, gVarC), iK, eVarAdd, true);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(final int index, final Collection<? extends T> elements) {
        return v.k(this, new z30.l() { // from class: l4.s
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SnapshotStateList.A(index, elements, (List) obj));
            }
        });
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        androidx.compose.runtime.snapshots.g gVarC;
        k0 firstStateRecord = getFirstStateRecord();
        kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        d0 d0Var = (d0) firstStateRecord;
        synchronized (androidx.compose.runtime.snapshots.j.M()) {
            gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
            d0 d0Var2 = (d0) androidx.compose.runtime.snapshots.j.n0(d0Var, this, gVarC);
            synchronized (v.f45880a) {
                d0Var2.m(c4.a.b());
                d0Var2.n(d0Var2.getModification() + 1);
                d0Var2.o(d0Var2.getStructuralChange() + 1);
            }
        }
        androidx.compose.runtime.snapshots.j.V(gVarC, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object element) {
        return v.g(this).j().contains(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> elements) {
        return v.g(this).j().containsAll(elements);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public T get(int index) {
        return v.g(this).j().get(index);
    }

    @Override // java.util.List
    public int indexOf(Object element) {
        return v.g(this).j().indexOf(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return v.g(this).j().isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object element) {
        return v.g(this).j().lastIndexOf(element);
    }

    @Override // java.util.List
    public ListIterator<T> listIterator() {
        return new c0(this, 0);
    }

    @Override // java.util.List
    public final /* bridge */ T remove(int i11) {
        return H(i11);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> elements) {
        int iK;
        c4.e<T> eVarJ;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zF;
        do {
            synchronized (v.f45880a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                d0 d0Var = (d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord);
                iK = d0Var.getModification();
                eVarJ = d0Var.j();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(eVarJ);
            c4.e<T> eVarRemoveAll = eVarJ.removeAll((Collection<? extends T>) elements);
            if (kotlin.jvm.internal.s.e(eVarRemoveAll, eVarJ)) {
                return false;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            d0 d0Var2 = (d0) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zF = v.f((d0) androidx.compose.runtime.snapshots.j.n0(d0Var2, this, gVarC), iK, eVarRemoveAll, true);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(final Collection<?> elements) {
        return v.k(this, new z30.l() { // from class: l4.r
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SnapshotStateList.J(elements, (List) obj));
            }
        });
    }

    @Override // java.util.List
    public T set(int index, T element) {
        int iK;
        c4.e<T> eVarJ;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zF;
        T t11 = get(index);
        do {
            synchronized (v.f45880a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                d0 d0Var = (d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord);
                iK = d0Var.getModification();
                eVarJ = d0Var.j();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(eVarJ);
            c4.e<T> eVar = eVarJ.set(index, element);
            if (kotlin.jvm.internal.s.e(eVar, eVarJ)) {
                return t11;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            d0 d0Var2 = (d0) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zF = v.f((d0) androidx.compose.runtime.snapshots.j.n0(d0Var2, this, gVarC), iK, eVar, false);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zF);
        return t11;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return D();
    }

    @Override // java.util.List
    public List<T> subList(int fromIndex, int toIndex) {
        if (!(fromIndex >= 0 && fromIndex <= toIndex && toIndex <= size())) {
            C3828f3.a("fromIndex or toIndex are out of bounds");
        }
        return new l0(this, fromIndex, toIndex);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.j.a(this);
    }

    public String toString() {
        k0 firstStateRecord = getFirstStateRecord();
        kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord)).j() + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        List<T> listL = L();
        int size = listL.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeValue(listL.get(i11));
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends T> elements) {
        int iK;
        c4.e<T> eVarJ;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zF;
        do {
            synchronized (v.f45880a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                d0 d0Var = (d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord);
                iK = d0Var.getModification();
                eVarJ = d0Var.j();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(eVarJ);
            c4.e<T> eVarAddAll = eVarJ.addAll(elements);
            if (kotlin.jvm.internal.s.e(eVarAddAll, eVarJ)) {
                return false;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            d0 d0Var2 = (d0) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zF = v.f((d0) androidx.compose.runtime.snapshots.j.n0(d0Var2, this, gVarC), iK, eVarAddAll, true);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List
    public ListIterator<T> listIterator(int index) {
        return new c0(this, index);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object element) {
        int iK;
        c4.e<T> eVarJ;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zF;
        do {
            synchronized (v.f45880a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                d0 d0Var = (d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord);
                iK = d0Var.getModification();
                eVarJ = d0Var.j();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(eVarJ);
            c4.e<T> eVarRemove = eVarJ.remove(element);
            if (kotlin.jvm.internal.s.e(eVarRemove, eVarJ)) {
                return false;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            d0 d0Var2 = (d0) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zF = v.f((d0) androidx.compose.runtime.snapshots.j.n0(d0Var2, this, gVarC), iK, eVarRemove, true);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) kotlin.jvm.internal.j.b(this, tArr);
    }

    public SnapshotStateList() {
        this(c4.a.b());
    }

    @Override // java.util.List
    public void add(int index, T element) {
        int iK;
        c4.e<T> eVarJ;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zF;
        do {
            synchronized (v.f45880a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                d0 d0Var = (d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord);
                iK = d0Var.getModification();
                eVarJ = d0Var.j();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(eVarJ);
            c4.e<T> eVarAdd = eVarJ.add(index, element);
            if (kotlin.jvm.internal.s.e(eVarAdd, eVarJ)) {
                return;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            d0 d0Var2 = (d0) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zF = v.f((d0) androidx.compose.runtime.snapshots.j.n0(d0Var2, this, gVarC), iK, eVarAdd, true);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zF);
    }
}
