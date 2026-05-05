package n2;

import android.content.Context;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ln2/f;", "Ln2/i2;", "Landroid/content/Context;", "context", "Ll6/e;", "density", "Lv4/r1;", "glowColor", "Lt2/h3;", "glowDrawPadding", "<init>", "(Landroid/content/Context;Ll6/e;JLt2/h3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ln2/h2;", "a", "()Ln2/h2;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/content/Context;", "b", "Ll6/e;", "c", "J", "d", "Lt2/h3;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f implements i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l6.e density;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long glowColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final t2.h3 glowDrawPadding;

    public /* synthetic */ f(Context context, l6.e eVar, long j11, t2.h3 h3Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, eVar, j11, h3Var);
    }

    @Override // n2.i2
    public h2 a() {
        return new e(this.context, this.density, this.glowColor, this.glowDrawPadding, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!kotlin.jvm.internal.s.e(f.class, other != null ? other.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.s.g(other, "null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory");
        f fVar = (f) other;
        return kotlin.jvm.internal.s.e(this.context, fVar.context) && kotlin.jvm.internal.s.e(this.density, fVar.density) && v4.r1.p(this.glowColor, fVar.glowColor) && kotlin.jvm.internal.s.e(this.glowDrawPadding, fVar.glowDrawPadding);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.density.hashCode()) * 31) + v4.r1.v(this.glowColor)) * 31) + this.glowDrawPadding.hashCode();
    }

    private f(Context context, l6.e eVar, long j11, t2.h3 h3Var) {
        this.context = context;
        this.density = eVar;
        this.glowColor = j11;
        this.glowDrawPadding = h3Var;
    }
}
