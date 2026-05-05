package m8;

import com.adyen.threeds2.R;
import d8.t;
import kotlin.Metadata;

/* JADX INFO: renamed from: m8.i, reason: from toString */
/* JADX INFO: compiled from: Spacer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lm8/i;", "Ld8/k;", "<init>", "()V", "copy", "()Ld8/k;", "", "toString", "()Ljava/lang/String;", "Ld8/t;", "a", "Ld8/t;", "d", "()Ld8/t;", "e", "(Ld8/t;)V", "modifier", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EmittableSpacer implements d8.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private t modifier = t.INSTANCE;

    @Override // d8.k
    public d8.k copy() {
        EmittableSpacer emittableSpacer = new EmittableSpacer();
        emittableSpacer.e(getModifier());
        return emittableSpacer;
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

    public String toString() {
        return "EmittableSpacer(modifier=" + getModifier() + ')';
    }
}
