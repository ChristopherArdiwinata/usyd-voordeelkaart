package a5;

import a5.h;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PathBuilder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\nJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0011J=\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"La5/f;", "", "<init>", "()V", "a", "()La5/f;", "", "x", "y", "h", "(FF)La5/f;", "dx", "dy", "i", "f", "g", "d", "(F)La5/f;", "e", "j", "k", "dx1", "dy1", "dx2", "dy2", "dx3", "dy3", "b", "(FFFFFF)La5/f;", "Ljava/util/ArrayList;", "La5/h;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "_nodes", "", "c", "()Ljava/util/List;", "nodes", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<h> _nodes = new ArrayList<>(32);

    public final f a() {
        this._nodes.add(h.b.f745c);
        return this;
    }

    public final f b(float dx1, float dy1, float dx2, float dy2, float dx3, float dy3) {
        this._nodes.add(new h.RelativeCurveTo(dx1, dy1, dx2, dy2, dx3, dy3));
        return this;
    }

    public final List<h> c() {
        return this._nodes;
    }

    public final f d(float x11) {
        this._nodes.add(new h.HorizontalTo(x11));
        return this;
    }

    public final f e(float dx2) {
        this._nodes.add(new h.RelativeHorizontalTo(dx2));
        return this;
    }

    public final f f(float x11, float y11) {
        this._nodes.add(new h.LineTo(x11, y11));
        return this;
    }

    public final f g(float dx2, float dy2) {
        this._nodes.add(new h.RelativeLineTo(dx2, dy2));
        return this;
    }

    public final f h(float x11, float y11) {
        this._nodes.add(new h.MoveTo(x11, y11));
        return this;
    }

    public final f i(float dx2, float dy2) {
        this._nodes.add(new h.RelativeMoveTo(dx2, dy2));
        return this;
    }

    public final f j(float y11) {
        this._nodes.add(new h.VerticalTo(y11));
        return this;
    }

    public final f k(float dy2) {
        this._nodes.add(new h.RelativeVerticalTo(dy2));
        return this;
    }
}
