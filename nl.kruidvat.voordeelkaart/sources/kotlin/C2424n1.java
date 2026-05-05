package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import l6.s;
import n5.d0;
import o4.m;
import z30.l;

/* JADX INFO: renamed from: l5.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OnRemeasuredModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Ll5/n1;", "Lo4/m$c;", "Ln5/d0;", "Lkotlin/Function1;", "Ll6/s;", "Ll30/j0;", "onSizeChanged", "<init>", "(Lz30/l;)V", "Z2", "size", "h", "(J)V", "p", "Lz30/l;", "", "q", "Z", "D2", "()Z", "shouldAutoInvalidate", "r", "J", "previousSize", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2424n1 extends m.c implements d0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private l<? super s, j0> onSizeChanged;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long previousSize;

    public C2424n1(l<? super s, j0> lVar) {
        this.onSizeChanged = lVar;
        long j11 = Integer.MIN_VALUE;
        this.previousSize = s.c((j11 & 4294967295L) | (j11 << 32));
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    public final void Z2(l<? super s, j0> onSizeChanged) {
        this.onSizeChanged = onSizeChanged;
        long j11 = Integer.MIN_VALUE;
        this.previousSize = s.c((j11 & 4294967295L) | (j11 << 32));
    }

    @Override // n5.d0
    public void h(long size) {
        if (s.e(this.previousSize, size)) {
            return;
        }
        this.onSizeChanged.invoke(s.b(size));
        this.previousSize = size;
    }
}
