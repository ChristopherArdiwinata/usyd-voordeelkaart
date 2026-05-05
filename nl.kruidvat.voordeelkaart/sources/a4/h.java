package a4;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3796b;
import kotlin.C3804c0;
import kotlin.InterfaceC3810d;
import kotlin.Metadata;
import kotlin.SlotWriter;
import kotlin.collections.u;
import n4.ComposeStackTraceFrame;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\u00020\u0010*\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0016\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017*\f\b\u0000\u0010\u0018\"\u00020\u00052\u00020\u0005¨\u0006\u0019"}, d2 = {"Lz3/t4;", "slots", "Lz3/d;", "", "applier", "", "index", "Ll30/j0;", "j", "(Lz3/t4;Lz3/d;I)V", "h", "(Lz3/t4;)I", "Lz3/b;", "anchor", "i", "(Lz3/t4;Lz3/b;Lz3/d;)I", "", "La4/f;", "errorContext", "writer", "f", "(Ljava/lang/Throwable;La4/f;Lz3/t4;Lz3/b;)Ljava/lang/Throwable;", "k", "(La4/f;Lz3/t4;)La4/f;", "IntParameter", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"a4/h$a", "La4/f;", "", "currentOffset", "", "Ln4/d;", "b", "(Ljava/lang/Integer;)Ljava/util/List;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SlotWriter f638b;

        a(f fVar, SlotWriter slotWriter) {
            this.f637a = fVar;
            this.f638b = slotWriter;
        }

        @Override // a4.f
        public List<ComposeStackTraceFrame> b(Integer currentOffset) {
            List<ComposeStackTraceFrame> listB = this.f637a.b(null);
            int parent = this.f638b.getParent();
            if (parent < 0) {
                return listB;
            }
            SlotWriter slotWriter = this.f638b;
            return u.P0(n4.c.b(slotWriter, currentOffset, parent, Integer.valueOf(slotWriter.L0(parent))), listB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable f(Throwable th2, final f fVar, final SlotWriter slotWriter, final C3796b c3796b) {
        return fVar == null ? th2 : n4.e.d(th2, new z30.a() { // from class: a4.g
            @Override // z30.a
            public final Object invoke() {
                return h.g(c3796b, slotWriter, fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n4.a g(C3796b c3796b, SlotWriter slotWriter, f fVar) {
        if (c3796b != null) {
            slotWriter.Y0(c3796b);
        }
        List listC = n4.c.c(slotWriter, null, 0, null, 7, null);
        ComposeStackTraceFrame composeStackTraceFrame = (ComposeStackTraceFrame) u.G0(listC);
        Integer groupOffset = composeStackTraceFrame != null ? composeStackTraceFrame.getGroupOffset() : null;
        List<ComposeStackTraceFrame> listB = fVar.b(groupOffset);
        if (groupOffset != null && !listB.isEmpty()) {
            listB = u.P0(u.e(ComposeStackTraceFrame.b((ComposeStackTraceFrame) u.s0(listB), 0, null, groupOffset, 3, null)), u.j0(listB, 1));
        }
        return new n4.a(u.P0(listC, listB));
    }

    private static final int h(SlotWriter slotWriter) {
        int currentGroup = slotWriter.getCurrentGroup();
        int parent = slotWriter.getParent();
        while (parent >= 0 && !slotWriter.w0(parent)) {
            parent = slotWriter.L0(parent);
        }
        int iL0 = parent + 1;
        int iJ0 = 0;
        while (iL0 < currentGroup) {
            if (slotWriter.q0(currentGroup, iL0)) {
                if (slotWriter.w0(iL0)) {
                    iJ0 = 0;
                }
                iL0++;
            } else {
                iJ0 += slotWriter.w0(iL0) ? 1 : slotWriter.J0(iL0);
                iL0 += slotWriter.l0(iL0);
            }
        }
        return iJ0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(SlotWriter slotWriter, C3796b c3796b, InterfaceC3810d<Object> interfaceC3810d) {
        int iC = slotWriter.C(c3796b);
        if (!(slotWriter.getCurrentGroup() < iC)) {
            C3804c0.c("Check failed");
        }
        j(slotWriter, interfaceC3810d, iC);
        int iH = h(slotWriter);
        while (slotWriter.getCurrentGroup() < iC) {
            if (slotWriter.p0(iC)) {
                if (slotWriter.v0()) {
                    interfaceC3810d.g(slotWriter.H0(slotWriter.getCurrentGroup()));
                    iH = 0;
                }
                slotWriter.m1();
            } else {
                iH += slotWriter.c1();
            }
        }
        if (!(slotWriter.getCurrentGroup() == iC)) {
            C3804c0.c("Check failed");
        }
        return iH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(SlotWriter slotWriter, InterfaceC3810d<Object> interfaceC3810d, int i11) {
        while (!slotWriter.r0(i11)) {
            slotWriter.d1();
            if (slotWriter.w0(slotWriter.getParent())) {
                interfaceC3810d.j();
            }
            slotWriter.S();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f k(f fVar, SlotWriter slotWriter) {
        return new a(fVar, slotWriter);
    }
}
