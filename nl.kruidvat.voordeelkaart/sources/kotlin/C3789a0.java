package kotlin;

import b4.b;
import com.adyen.threeds2.R;
import f2.i1;
import f2.t0;
import f2.u0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import m20.a;
import z30.p;

/* JADX INFO: renamed from: z3.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComposerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f\"\b\b\u0000\u0010\f*\u00020\b\"\b\b\u0001\u0010\r*\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0015\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u0017\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0016\u001a3\u0010\u001c\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00130\u00182\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010 \u001a\u0004\u0018\u00010\u0013*\b\u0012\u0004\u0012\u00020\u00130\u00182\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!\u001a#\u0010\"\u001a\u0004\u0018\u00010\u0013*\b\u0012\u0004\u0012\u00020\u00130\u00182\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#\u001a)\u0010$\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00130\u00182\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010'\u001a\u00020\u0006*\u00020&H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010)\u001a\u00020&*\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*\u001a#\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0012*\u00020+2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/\u001a#\u00102\u001a\u00020\u0006*\u0002002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103\u001a+\u00107\u001a\u00020\u0006*\u0002002\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u00108\"$\u0010<\u001a\u0012\u0012\u0004\u0012\u00020\u001309j\b\u0012\u0004\u0012\u00020\u0013`:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010;\"\u0018\u0010@\u001a\u00020\b*\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lz3/t4;", "Lz3/f4;", "rememberManager", "Ll30/j0;", "t", "(Lz3/t4;Lz3/f4;)V", "", "index", "", "data", a.f49006c, "(Lz3/t4;ILjava/lang/Object;)V", "K", "V", "initialCapacity", "Lb4/b;", "B", "(I)Lf2/t0;", "", "Lz3/p1;", "location", "x", "(Ljava/util/List;I)I", "w", "", "Lz3/p3;", "scope", "instance", "A", "(Ljava/util/List;ILz3/p3;Ljava/lang/Object;)V", "start", "end", "y", "(Ljava/util/List;II)Lz3/p1;", "E", "(Ljava/util/List;I)Lz3/p1;", "F", "(Ljava/util/List;II)V", "", "q", "(Z)I", "p", "(I)Z", "Lz3/q4;", "Lz3/b;", "anchor", "r", "(Lz3/q4;Lz3/b;)Ljava/util/List;", "Lz3/p4;", "root", "v", "(Lz3/p4;II)I", "a", "b", "common", "C", "(Lz3/p4;III)I", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "Ljava/util/Comparator;", "InvalidationLocationAscending", "Lz3/s1;", "z", "(Lz3/s1;)Ljava/lang/Object;", "joinedKey", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3789a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<C3896p1> f91422a = new Comparator() { // from class: z3.y
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C3789a0.c((C3896p1) obj, (C3896p1) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(List<C3896p1> list, int i11, C3898p3 c3898p3, Object obj) {
        int iX = x(list, i11);
        if (iX < 0) {
            int i12 = -(iX + 1);
            if (!(obj instanceof InterfaceC3965z0)) {
                obj = null;
            }
            list.add(i12, new C3896p1(c3898p3, i11, obj));
            return;
        }
        C3896p1 c3896p1 = list.get(iX);
        if (!(obj instanceof InterfaceC3965z0)) {
            c3896p1.e(null);
            return;
        }
        Object instances = c3896p1.getInstances();
        if (instances == null) {
            c3896p1.e(obj);
        } else if (instances instanceof u0) {
            ((u0) instances).h(obj);
        } else {
            c3896p1.e(i1.c(instances, obj));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <K, V> t0<Object, Object> B(int i11) {
        return b.d(new t0(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int C(SlotReader slotReader, int i11, int i12, int i13) {
        if (i11 != i12) {
            if (i11 == i13 || i12 == i13) {
                return i13;
            }
            if (slotReader.Q(i11) == i12) {
                return i12;
            }
            if (slotReader.Q(i12) != i11) {
                if (slotReader.Q(i11) == slotReader.Q(i12)) {
                    return slotReader.Q(i11);
                }
                int iV = v(slotReader, i11, i13);
                int iV2 = v(slotReader, i12, i13);
                int i14 = iV - iV2;
                for (int i15 = 0; i15 < i14; i15++) {
                    i11 = slotReader.Q(i11);
                }
                int i16 = iV2 - iV;
                for (int i17 = 0; i17 < i16; i17++) {
                    i12 = slotReader.Q(i12);
                }
                while (i11 != i12) {
                    i11 = slotReader.Q(i11);
                    i12 = slotReader.Q(i12);
                }
                return i11;
            }
        }
        return i11;
    }

    private static final void D(SlotWriter slotWriter, int i11, Object obj) {
        Object objI = slotWriter.I(i11);
        if (obj == objI) {
            return;
        }
        C3804c0.c("Slot table is out of sync (expected " + obj + ", got " + objI + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3896p1 E(List<C3896p1> list, int i11) {
        int iX = x(list, i11);
        if (iX >= 0) {
            return list.remove(iX);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(List<C3896p1> list, int i11, int i12) {
        int iW = w(list, i11);
        while (iW < list.size() && list.get(iW).getLocation() < i12) {
            list.remove(iW);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(C3896p1 c3896p1, C3896p1 c3896p12) {
        return s.k(c3896p1.getLocation(), c3896p12.getLocation());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(int i11) {
        return i11 != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Object> r(C3906q4 c3906q4, C3796b c3796b) {
        ArrayList arrayList = new ArrayList();
        SlotReader slotReaderX = c3906q4.x();
        try {
            s(slotReaderX, arrayList, c3906q4.c(c3796b));
            j0 j0Var = j0.f45804a;
            return arrayList;
        } finally {
            slotReaderX.d();
        }
    }

    private static final void s(SlotReader slotReader, List<Object> list, int i11) {
        if (slotReader.K(i11)) {
            list.add(slotReader.M(i11));
            return;
        }
        int iF = i11 + 1;
        int iF2 = i11 + slotReader.F(i11);
        while (iF < iF2) {
            s(slotReader, list, iF);
            iF += slotReader.F(iF);
        }
    }

    public static final void t(final SlotWriter slotWriter, final InterfaceC3829f4 interfaceC3829f4) {
        slotWriter.X(slotWriter.getCurrentGroup(), new p() { // from class: z3.z
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return C3789a0.u(interfaceC3829f4, slotWriter, ((Integer) obj).intValue(), obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(InterfaceC3829f4 interfaceC3829f4, SlotWriter slotWriter, int i11, Object obj) {
        if (obj instanceof InterfaceC3880n) {
            interfaceC3829f4.a((InterfaceC3880n) obj);
        } else if (!(obj instanceof C3864k4)) {
            if (obj instanceof C3843h4) {
                D(slotWriter, i11, obj);
                interfaceC3829f4.c((C3843h4) obj);
            } else if (obj instanceof C3898p3) {
                D(slotWriter, i11, obj);
                ((C3898p3) obj).A();
            }
        }
        return j0.f45804a;
    }

    private static final int v(SlotReader slotReader, int i11, int i12) {
        int i13 = 0;
        while (i11 > 0 && i11 != i12) {
            i11 = slotReader.Q(i11);
            i13++;
        }
        return i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int w(List<C3896p1> list, int i11) {
        int iX = x(list, i11);
        return iX < 0 ? -(iX + 1) : iX;
    }

    private static final int x(List<C3896p1> list, int i11) {
        int size = list.size() - 1;
        int i12 = 0;
        while (i12 <= size) {
            int i13 = (i12 + size) >>> 1;
            int iK = s.k(list.get(i13).getLocation(), i11);
            if (iK < 0) {
                i12 = i13 + 1;
            } else {
                if (iK <= 0) {
                    return i13;
                }
                size = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3896p1 y(List<C3896p1> list, int i11, int i12) {
        int iW = w(list, i11);
        if (iW >= list.size()) {
            return null;
        }
        C3896p1 c3896p1 = list.get(iW);
        if (c3896p1.getLocation() < i12) {
            return c3896p1;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object z(C3917s1 c3917s1) {
        return c3917s1.getObjectKey() != null ? new JoinedKey(Integer.valueOf(c3917s1.getKey()), c3917s1.getObjectKey()) : Integer.valueOf(c3917s1.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(boolean z11) {
        return z11 ? 1 : 0;
    }
}
