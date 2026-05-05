package s4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import v4.a3;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\f\u0010\nR\"\u0010\u0014\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010*\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010-\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010,R\u0011\u00101\u001a\u00020.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00104¨\u00068"}, d2 = {"Ls4/e;", "Ll6/e;", "<init>", "()V", "Lkotlin/Function1;", "Lx4/f;", "Ll30/j0;", "block", "Ls4/l;", "e", "(Lz30/l;)Ls4/l;", "Lx4/c;", "h", "Ls4/b;", "a", "Ls4/b;", "getCacheParams$ui", "()Ls4/b;", "l", "(Ls4/b;)V", "cacheParams", "b", "Ls4/l;", "d", "()Ls4/l;", "s", "(Ls4/l;)V", "drawResult", "c", "Lx4/c;", "getContentDrawScope$ui", "()Lx4/c;", "o", "(Lx4/c;)V", "contentDrawScope", "Lkotlin/Function0;", "Lv4/a3;", "Lz30/a;", "getGraphicsContextProvider$ui", "()Lz30/a;", "u", "(Lz30/a;)V", "graphicsContextProvider", "Lu4/k;", "()J", "size", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "", "getDensity", "()F", "density", "N1", "fontScale", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements l6.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b cacheParams = p.f67066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private l drawResult;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private x4.c contentDrawScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private z30.a<? extends a3> graphicsContextProvider;

    /* JADX INFO: compiled from: DrawModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/c;", "Ll30/j0;", "a", "(Lx4/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<x4.c, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<x4.f, j0> f67059b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super x4.f, j0> lVar) {
            super(1);
            this.f67059b = lVar;
        }

        public final void a(x4.c cVar) {
            this.f67059b.invoke(cVar);
            cVar.q2();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(x4.c cVar) {
            a(cVar);
            return j0.f45804a;
        }
    }

    @Override // l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return this.cacheParams.getDensity().getFontScale();
    }

    public final long a() {
        return this.cacheParams.a();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final l getDrawResult() {
        return this.drawResult;
    }

    public final l e(z30.l<? super x4.f, j0> block) {
        return h(new a(block));
    }

    @Override // l6.e
    public float getDensity() {
        return this.cacheParams.getDensity().getDensity();
    }

    public final l6.u getLayoutDirection() {
        return this.cacheParams.getLayoutDirection();
    }

    public final l h(z30.l<? super x4.c, j0> block) {
        l lVar = new l(block);
        this.drawResult = lVar;
        return lVar;
    }

    public final void l(b bVar) {
        this.cacheParams = bVar;
    }

    public final void o(x4.c cVar) {
        this.contentDrawScope = cVar;
    }

    public final void s(l lVar) {
        this.drawResult = lVar;
    }

    public final void u(z30.a<? extends a3> aVar) {
        this.graphicsContextProvider = aVar;
    }
}
