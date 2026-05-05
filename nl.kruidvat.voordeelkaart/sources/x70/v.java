package x70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import u70.e;
import x60.m0;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lx70/v;", "Ls70/b;", "Lx70/u;", "<init>", "()V", "Lv70/f;", "encoder", "value", "Ll30/j0;", "h", "(Lv70/f;Lx70/u;)V", "Lv70/e;", "decoder", "g", "(Lv70/e;)Lx70/u;", "Lu70/f;", "b", "Lu70/f;", "a", "()Lu70/f;", "descriptor", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class v implements s70.b<u> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f86266a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final u70.f descriptor = u70.k.b("kotlinx.serialization.json.JsonLiteral", e.i.f75350a);

    private v() {
    }

    @Override // s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a */
    public u70.f getDescriptor() {
        return descriptor;
    }

    @Override // s70.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public u d(v70.e decoder) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        h hVarE = r.d(decoder).e();
        if (hVarE instanceof u) {
            return (u) hVarE;
        }
        throw y70.w.e(-1, "Unexpected JSON element, expected JsonLiteral, had " + o0.c(hVarE.getClass()), hVarE.toString());
    }

    @Override // s70.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void e(v70.f encoder, u value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(value, "value");
        r.h(encoder);
        if (value.getIsString()) {
            encoder.F(value.getContent());
            return;
        }
        if (value.getCoerceToInlineType() != null) {
            encoder.C(value.getCoerceToInlineType()).F(value.getContent());
            return;
        }
        Long lX = x60.r.x(value.getContent());
        if (lX != null) {
            encoder.o(lX.longValue());
            return;
        }
        l30.e0 e0VarI = m0.i(value.getContent());
        if (e0VarI != null) {
            encoder.C(t70.a.F(l30.e0.INSTANCE).getDescriptor()).o(e0VarI.getData());
            return;
        }
        Double dS = x60.r.s(value.getContent());
        if (dS != null) {
            encoder.h(dS.doubleValue());
            return;
        }
        Boolean boolL1 = x60.r.l1(value.getContent());
        if (boolL1 != null) {
            encoder.v(boolL1.booleanValue());
        } else {
            encoder.F(value.getContent());
        }
    }
}
