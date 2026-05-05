package x70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l30.j0;
import u70.d;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lx70/q;", "Ls70/b;", "Lx70/h;", "<init>", "()V", "Lv70/f;", "encoder", "value", "Ll30/j0;", "t", "(Lv70/f;Lx70/h;)V", "Lv70/e;", "decoder", "s", "(Lv70/e;)Lx70/h;", "Lu70/f;", "b", "Lu70/f;", "a", "()Lu70/f;", "descriptor", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q implements s70.b<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f86260a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final u70.f descriptor = u70.k.d("kotlinx.serialization.json.JsonElement", d.b.f75341a, new u70.f[0], new z30.l() { // from class: x70.k
        @Override // z30.l
        public final Object invoke(Object obj) {
            return q.m((u70.a) obj);
        }
    });

    private q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(u70.a buildSerialDescriptor) {
        kotlin.jvm.internal.s.i(buildSerialDescriptor, "$this$buildSerialDescriptor");
        u70.a.b(buildSerialDescriptor, "JsonPrimitive", r.f(new z30.a() { // from class: x70.l
            @Override // z30.a
            public final Object invoke() {
                return q.n();
            }
        }), null, false, 12, null);
        u70.a.b(buildSerialDescriptor, "JsonNull", r.f(new z30.a() { // from class: x70.m
            @Override // z30.a
            public final Object invoke() {
                return q.o();
            }
        }), null, false, 12, null);
        u70.a.b(buildSerialDescriptor, "JsonLiteral", r.f(new z30.a() { // from class: x70.n
            @Override // z30.a
            public final Object invoke() {
                return q.p();
            }
        }), null, false, 12, null);
        u70.a.b(buildSerialDescriptor, "JsonObject", r.f(new z30.a() { // from class: x70.o
            @Override // z30.a
            public final Object invoke() {
                return q.q();
            }
        }), null, false, 12, null);
        u70.a.b(buildSerialDescriptor, "JsonArray", r.f(new z30.a() { // from class: x70.p
            @Override // z30.a
            public final Object invoke() {
                return q.r();
            }
        }), null, false, 12, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u70.f n() {
        return f0.f86257a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u70.f o() {
        return z.f86269a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u70.f p() {
        return v.f86266a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u70.f q() {
        return d0.f86236a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u70.f r() {
        return d.f86231a.getDescriptor();
    }

    @Override // s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a */
    public u70.f getDescriptor() {
        return descriptor;
    }

    @Override // s70.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public h d(v70.e decoder) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        return r.d(decoder).e();
    }

    @Override // s70.i
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void e(v70.f encoder, h value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(value, "value");
        r.h(encoder);
        if (value instanceof e0) {
            encoder.l(f0.f86257a, value);
        } else if (value instanceof b0) {
            encoder.l(d0.f86236a, value);
        } else {
            if (!(value instanceof c)) {
                throw new NoWhenBranchMatchedException();
            }
            encoder.l(d.f86231a, value);
        }
    }
}
