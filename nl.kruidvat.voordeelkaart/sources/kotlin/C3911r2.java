package kotlin;

import com.adyen.threeds2.R;
import h4.b;
import h4.c;
import kotlin.Metadata;
import l30.j0;
import z30.a;

/* JADX INFO: renamed from: z3.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancellationHandle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lz3/r2;", "Lz3/h;", "Lkotlin/Function0;", "Ll30/j0;", "action", "<init>", "(Lz30/a;)V", "cancel", "()V", "b", "Lz30/a;", "Lh4/b;", "c", "Lh4/c;", "didFireCancellation", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3911r2 implements InterfaceC3838h {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a<j0> action;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c didFireCancellation = b.b(false);

    public C3911r2(a<j0> aVar) {
        this.action = aVar;
    }

    @Override // kotlin.InterfaceC3838h
    public void cancel() {
        if (b.d(this.didFireCancellation, true)) {
            return;
        }
        this.action.invoke();
    }
}
