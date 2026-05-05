package kotlin;

import com.adyen.threeds2.R;
import d8.k;
import d8.t;
import kotlin.Metadata;

/* JADX INFO: renamed from: f8.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IgnoreResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\f\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lf8/v;", "Ld8/k;", "<init>", "()V", "a", "()Lf8/v;", "Ld8/t;", "Ld8/t;", "d", "()Ld8/t;", "e", "(Ld8/t;)V", "modifier", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1958v implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private t modifier = t.INSTANCE;

    @Override // d8.k
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1958v copy() {
        C1958v c1958v = new C1958v();
        c1958v.e(getModifier());
        return c1958v;
    }

    @Override // d8.k
    /* JADX INFO: renamed from: d, reason: from getter */
    public t getModifier() {
        return this.modifier;
    }

    @Override // d8.k
    public void e(t tVar) {
        this.modifier = tVar;
    }
}
