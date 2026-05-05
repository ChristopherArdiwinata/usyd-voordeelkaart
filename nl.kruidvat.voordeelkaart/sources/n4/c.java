package n4;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC3818e0;
import kotlin.C3796b;
import kotlin.C3804c0;
import kotlin.C3843h4;
import kotlin.C3906q4;
import kotlin.C3950x;
import kotlin.InterfaceC3836g4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.SlotReader;
import kotlin.SlotWriter;
import l30.j0;

/* JADX INFO: compiled from: ComposeStackTraceBuilder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u0003*\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lz3/t4;", "", "child", "", "group", "parent", "", "Ln4/d;", "b", "(Lz3/t4;Ljava/lang/Object;ILjava/lang/Integer;)Ljava/util/List;", "Lz3/p4;", "a", "(Lz3/p4;)Ljava/util/List;", "g", "(Lz3/p4;ILjava/lang/Object;)Ljava/util/List;", "Lz3/q4;", "Lkotlin/Function1;", "", "filter", "Ln4/s;", "d", "(Lz3/q4;Lz30/l;)Ln4/s;", "Lz3/e0;", "context", "e", "(Lz3/q4;Lz3/e0;)Ljava/lang/Integer;", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final List<ComposeStackTraceFrame> a(SlotReader slotReader) {
        if (slotReader.getClosed() || slotReader.getGroupsSize() == 0) {
            return kotlin.collections.u.n();
        }
        w wVar = new w(slotReader);
        int parent = slotReader.getParent();
        Object objValueOf = Integer.valueOf(slotReader.y());
        while (parent >= 0) {
            wVar.f(slotReader.D(parent), slotReader.H(parent) ? slotReader.E(parent) : InterfaceC3901q.INSTANCE.a(), slotReader.getTable().F(parent), objValueOf);
            objValueOf = slotReader.a(parent);
            parent = slotReader.Q(parent);
        }
        return wVar.i();
    }

    public static final List<ComposeStackTraceFrame> b(SlotWriter slotWriter, Object obj, int i11, Integer num) {
        int iJ0;
        if (slotWriter.getClosed() || slotWriter.f0() == 0) {
            return kotlin.collections.u.n();
        }
        a0 a0Var = new a0(slotWriter);
        int iIntValue = num != null ? num.intValue() : slotWriter.getParent() < 0 ? slotWriter.L0(i11) : slotWriter.getParent();
        if (obj == null) {
            obj = Integer.valueOf(slotWriter.m0(i11));
        }
        if (slotWriter.x0(i11)) {
            iJ0 = slotWriter.j0(i11);
        } else {
            int iL0 = iIntValue >= 0 ? slotWriter.L0(iIntValue) : iIntValue;
            iJ0 = slotWriter.j0(iIntValue);
            int i12 = iIntValue;
            iIntValue = iL0;
            i11 = i12;
        }
        while (i11 >= 0) {
            a0Var.f(iJ0, slotWriter.n0(i11) ? slotWriter.k0(i11) : InterfaceC3901q.INSTANCE.a(), slotWriter.k1(i11), obj);
            obj = slotWriter.B(i11);
            if (iIntValue >= 0) {
                int iL02 = slotWriter.L0(iIntValue);
                iJ0 = slotWriter.j0(iIntValue);
                int i13 = iIntValue;
                iIntValue = iL02;
                i11 = i13;
            } else {
                i11 = iIntValue;
            }
        }
        return a0Var.i();
    }

    public static /* synthetic */ List c(SlotWriter slotWriter, Object obj, int i11, Integer num, int i12, Object obj2) {
        if ((i12 & 1) != 0) {
            obj = null;
        }
        if ((i12 & 2) != 0) {
            i11 = slotWriter.getCurrentGroup();
        }
        if ((i12 & 4) != 0) {
            num = null;
        }
        return b(slotWriter, obj, i11, num);
    }

    public static final ObjectLocation d(C3906q4 c3906q4, z30.l<Object, Boolean> lVar) {
        SlotReader slotReaderX = c3906q4.x();
        for (int i11 = 0; i11 < c3906q4.getGroupsSize(); i11++) {
            try {
                if (slotReaderX.K(i11) && lVar.invoke(slotReaderX.M(i11)).booleanValue()) {
                    return new ObjectLocation(i11, null);
                }
                int iV = slotReaderX.V(i11);
                for (int i12 = 0; i12 < iV; i12++) {
                    if (lVar.invoke(slotReaderX.C(i11, i12)).booleanValue()) {
                        return new ObjectLocation(i11, Integer.valueOf(i12));
                    }
                }
            } finally {
                slotReaderX.d();
            }
        }
        j0 j0Var = j0.f45804a;
        return null;
    }

    public static final Integer e(C3906q4 c3906q4, AbstractC3818e0 abstractC3818e0) {
        SlotReader slotReaderX = c3906q4.x();
        try {
            return f(slotReaderX, abstractC3818e0, 0, slotReaderX.getGroupsSize());
        } finally {
            slotReaderX.d();
        }
    }

    private static final Integer f(SlotReader slotReader, AbstractC3818e0 abstractC3818e0, int i11, int i12) {
        Integer numF;
        while (true) {
            if (i11 >= i12) {
                return null;
            }
            int iF = slotReader.F(i11) + i11;
            if (slotReader.G(i11) && slotReader.D(i11) == 206 && kotlin.jvm.internal.s.e(slotReader.E(i11), C3804c0.l())) {
                Object objC = slotReader.C(i11, 0);
                C3843h4 c3843h4 = objC instanceof C3843h4 ? (C3843h4) objC : null;
                InterfaceC3836g4 wrapped = c3843h4 != null ? c3843h4.getWrapped() : null;
                C3950x.a aVar = wrapped instanceof C3950x.a ? (C3950x.a) wrapped : null;
                if (aVar != null && kotlin.jvm.internal.s.e(aVar.getRef(), abstractC3818e0)) {
                    return Integer.valueOf(i11);
                }
            }
            if (slotReader.e(i11) && (numF = f(slotReader, abstractC3818e0, i11 + 1, iF)) != null) {
                return Integer.valueOf(numF.intValue());
            }
            i11 = iF;
        }
    }

    public static final List<ComposeStackTraceFrame> g(SlotReader slotReader, int i11, Object obj) {
        w wVar = new w(slotReader);
        int iQ = slotReader.Q(i11);
        C3796b c3796bA = slotReader.a(i11);
        while (i11 >= 0) {
            wVar.f(slotReader.D(i11), slotReader.H(i11) ? slotReader.E(i11) : InterfaceC3901q.INSTANCE.a(), slotReader.getTable().F(i11), obj);
            if (iQ >= 0) {
                C3796b c3796b = c3796bA;
                c3796bA = slotReader.a(iQ);
                i11 = iQ;
                iQ = slotReader.Q(iQ);
                obj = c3796b;
            } else {
                i11 = iQ;
                obj = c3796bA;
            }
        }
        return wVar.i();
    }
}
