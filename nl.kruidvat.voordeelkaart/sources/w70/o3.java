package w70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lw70/o3;", "Ls70/b;", "Ll30/j0;", "<init>", "()V", "Lv70/f;", "encoder", "value", "h", "(Lv70/f;Ll30/j0;)V", "Lv70/e;", "decoder", "g", "(Lv70/e;)V", "Lu70/f;", "a", "()Lu70/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o3 implements s70.b<l30.j0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o3 f83371b = new o3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ u1<l30.j0> f83372a = new u1<>("kotlin.Unit", l30.j0.f45804a);

    private o3() {
    }

    @Override // s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a */
    public u70.f getDescriptor() {
        return this.f83372a.getDescriptor();
    }

    @Override // s70.a
    public /* bridge */ /* synthetic */ Object d(v70.e eVar) {
        g(eVar);
        return l30.j0.f45804a;
    }

    public void g(v70.e decoder) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        this.f83372a.d(decoder);
    }

    @Override // s70.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void e(v70.f encoder, l30.j0 value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(value, "value");
        this.f83372a.e(encoder, value);
    }
}
