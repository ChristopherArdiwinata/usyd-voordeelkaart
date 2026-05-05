package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3835g3;
import kotlin.InterfaceC3827f2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: h2.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0010\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lh2/v;", "", "Lh2/c0;", "targetContentEnter", "Lh2/e0;", "initialContentExit", "", "targetContentZIndex", "Lh2/j1;", "sizeTransform", "<init>", "(Lh2/c0;Lh2/e0;FLh2/j1;)V", "a", "Lh2/c0;", "c", "()Lh2/c0;", "b", "Lh2/e0;", "()Lh2/e0;", "<set-?>", "Lz3/f2;", "d", "()F", "setTargetContentZIndex", "(F)V", "value", "Lh2/j1;", "()Lh2/j1;", "setSizeTransform$animation", "(Lh2/j1;)V", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2248v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC2194c0 targetContentEnter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AbstractC2200e0 initialContentExit;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 targetContentZIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2216j1 sizeTransform;

    public C2248v(AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, float f11, InterfaceC2216j1 interfaceC2216j1) {
        this.targetContentEnter = abstractC2194c0;
        this.initialContentExit = abstractC2200e0;
        this.targetContentZIndex = C3835g3.a(f11);
        this.sizeTransform = interfaceC2216j1;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AbstractC2200e0 getInitialContentExit() {
        return this.initialContentExit;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final InterfaceC2216j1 getSizeTransform() {
        return this.sizeTransform;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final AbstractC2194c0 getTargetContentEnter() {
        return this.targetContentEnter;
    }

    public final float d() {
        return this.targetContentZIndex.a();
    }

    public /* synthetic */ C2248v(AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, float f11, InterfaceC2216j1 interfaceC2216j1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC2194c0, abstractC2200e0, (i11 & 4) != 0 ? 0.0f : f11, (i11 & 8) != 0 ? C2199e.d(false, null, 3, null) : interfaceC2216j1);
    }
}
