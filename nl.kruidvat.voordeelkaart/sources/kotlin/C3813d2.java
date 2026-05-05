package kotlin;

import b4.a;
import com.adyen.threeds2.R;
import f2.a1;
import f2.f1;
import f2.g1;
import f2.q0;
import f2.t0;
import kotlin.Metadata;
import l30.j0;
import z30.l;

/* JADX INFO: renamed from: z3.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00000\u000b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lz3/d2;", "", "Lz3/q4;", "slotTable", "<init>", "(Lz3/q4;)V", "Lz3/d;", "applier", "Lf2/a1;", "Lz3/e2;", "references", "Lf2/f1;", "e", "(Lz3/d;Lf2/a1;)Lf2/f1;", "a", "Lz3/q4;", "f", "()Lz3/q4;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3813d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3906q4 slotTable;

    public C3813d2(C3906q4 c3906q4) {
        this.slotTable = c3906q4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer b(C3813d2 c3813d2, C3820e2 c3820e2) {
        return Integer.valueOf(c3813d2.slotTable.c(c3820e2.getAnchor()));
    }

    private static final void c(SlotWriter slotWriter, int i11) {
        while (slotWriter.getParent() >= 0 && slotWriter.getCurrentGroupEnd() <= i11) {
            slotWriter.d1();
            slotWriter.S();
        }
    }

    private static final void d(SlotWriter slotWriter, int i11) {
        c(slotWriter, i11);
        while (slotWriter.getCurrentGroup() != i11 && !slotWriter.u0()) {
            if (i11 < C3804c0.i(slotWriter)) {
                slotWriter.m1();
            } else {
                slotWriter.c1();
            }
        }
        if (!(slotWriter.getCurrentGroup() == i11)) {
            C3804c0.c("Unexpected slot table structure");
        }
        slotWriter.m1();
    }

    public final f1<C3820e2, C3813d2> e(InterfaceC3810d<?> applier, a1<C3820e2> references) {
        Object[] objArr = references.content;
        int i11 = references._size;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = 1;
            if (i13 >= i11) {
                break;
            }
            if (this.slotTable.B(((C3820e2) objArr[i13]).getAnchor())) {
                i13++;
            } else {
                q0 q0Var = new q0(i12, i14, null);
                Object[] objArr2 = references.content;
                int i15 = references._size;
                for (int i16 = 0; i16 < i15; i16++) {
                    Object obj = objArr2[i16];
                    if (this.slotTable.B(((C3820e2) obj).getAnchor())) {
                        q0Var.n(obj);
                    }
                }
                references = q0Var;
            }
        }
        a1 a1VarD = a.d(references, new l() { // from class: z3.c2
            @Override // z30.l
            public final Object invoke(Object obj2) {
                return C3813d2.b(this.f91464a, (C3820e2) obj2);
            }
        });
        if (a1VarD.g()) {
            return g1.a();
        }
        t0 t0VarC = g1.c();
        SlotWriter slotWriterA = this.slotTable.A();
        try {
            Object[] objArr3 = a1VarD.content;
            int i17 = a1VarD._size;
            for (int i18 = 0; i18 < i17; i18++) {
                C3820e2 c3820e2 = (C3820e2) objArr3[i18];
                int iC = slotWriterA.C(c3820e2.getAnchor());
                int iL0 = slotWriterA.L0(iC);
                c(slotWriterA, iL0);
                d(slotWriterA, iL0);
                slotWriterA.A(iC - slotWriterA.getCurrentGroup());
                t0VarC.x(c3820e2, C3804c0.e(c3820e2.getComposition(), c3820e2, slotWriterA, applier));
            }
            c(slotWriterA, Integer.MAX_VALUE);
            j0 j0Var = j0.f45804a;
            slotWriterA.K(true);
            return t0VarC;
        } catch (Throwable th2) {
            slotWriterA.K(false);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final C3906q4 getSlotTable() {
        return this.slotTable;
    }
}
