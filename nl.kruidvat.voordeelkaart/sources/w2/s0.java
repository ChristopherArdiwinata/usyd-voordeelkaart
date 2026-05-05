package w2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import w2.d1;

/* JADX INFO: compiled from: LazyGridMeasuredLineProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b!\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aJ;\u0010#\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\"\u001a\u00020\u0006H&¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lw2/s0;", "", "", "isVertical", "Lw2/z0;", "slots", "", "gridItemsCount", "spaceBetweenLines", "Lw2/q0;", "measuredItemProvider", "Lw2/d1;", "spanLayoutProvider", "<init>", "(ZLw2/z0;IILw2/q0;Lw2/d1;)V", "startSlot", "span", "Ll6/c;", "a", "(II)J", "index", "e", "(I)I", "lineIndex", "Lw2/r0;", "c", "(I)Lw2/r0;", "d", "", "Lw2/p0;", "items", "", "Lw2/c;", "spans", "mainAxisSpacing", "b", "(I[Lw2/p0;Ljava/util/List;I)Lw2/r0;", "Z", "Lw2/z0;", "I", "Lw2/q0;", "f", "Lw2/d1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z0 slots;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int gridItemsCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int spaceBetweenLines;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final q0 measuredItemProvider;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final d1 spanLayoutProvider;

    public s0(boolean z11, z0 z0Var, int i11, int i12, q0 q0Var, d1 d1Var) {
        this.isVertical = z11;
        this.slots = z0Var;
        this.gridItemsCount = i11;
        this.spaceBetweenLines = i12;
        this.measuredItemProvider = q0Var;
        this.spanLayoutProvider = d1Var;
    }

    public final long a(int startSlot, int span) {
        int i11;
        if (span == 1) {
            i11 = this.slots.getSizes()[startSlot];
        } else {
            int i12 = (span + startSlot) - 1;
            i11 = (this.slots.getPositions()[i12] + this.slots.getSizes()[i12]) - this.slots.getPositions()[startSlot];
        }
        int iF = f40.k.f(i11, 0);
        return this.isVertical ? l6.c.INSTANCE.e(iF) : l6.c.INSTANCE.d(iF);
    }

    public abstract r0 b(int index, p0[] items, List<c> spans, int mainAxisSpacing);

    public final r0 c(int lineIndex) {
        d1.c cVarD = this.spanLayoutProvider.d(lineIndex);
        int size = cVarD.b().size();
        int i11 = (size == 0 || cVarD.getFirstItemIndex() + size == this.gridItemsCount) ? 0 : this.spaceBetweenLines;
        p0[] p0VarArr = new p0[size];
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            int iD = c.d(cVarD.b().get(i13).getPackedValue());
            p0 p0VarE = this.measuredItemProvider.e(cVarD.getFirstItemIndex() + i13, a(i12, iD), i12, iD, i11);
            i12 += iD;
            l30.j0 j0Var = l30.j0.f45804a;
            p0VarArr[i13] = p0VarE;
        }
        return b(lineIndex, p0VarArr, cVarD.b(), i11);
    }

    public final r0 d(int lineIndex) {
        return c(lineIndex);
    }

    public final int e(int index) {
        d1 d1Var = this.spanLayoutProvider;
        return d1Var.k(index, d1Var.getSlotsPerLine());
    }
}
