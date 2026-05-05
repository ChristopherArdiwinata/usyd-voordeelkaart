package kotlin;

import com.adyen.threeds2.R;
import i2.h0;
import kotlin.Metadata;
import l6.s;
import z30.p;

/* JADX INFO: renamed from: h2.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00062\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R/\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lh2/k1;", "Lh2/j1;", "", "clip", "Lkotlin/Function2;", "Ll6/s;", "Li2/h0;", "sizeAnimationSpec", "<init>", "(ZLz30/p;)V", "initialSize", "targetSize", "a", "(JJ)Li2/h0;", "Z", "h", "()Z", "b", "Lz30/p;", "getSizeAnimationSpec", "()Lz30/p;", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2219k1 implements InterfaceC2216j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean clip;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p<s, s, h0<s>> sizeAnimationSpec;

    /* JADX WARN: Multi-variable type inference failed */
    public C2219k1(boolean z11, p<? super s, ? super s, ? extends h0<s>> pVar) {
        this.clip = z11;
        this.sizeAnimationSpec = pVar;
    }

    @Override // kotlin.InterfaceC2216j1
    public h0<s> a(long initialSize, long targetSize) {
        return this.sizeAnimationSpec.invoke(s.b(initialSize), s.b(targetSize));
    }

    @Override // kotlin.InterfaceC2216j1
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getClip() {
        return this.clip;
    }
}
