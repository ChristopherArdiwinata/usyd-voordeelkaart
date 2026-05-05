package wv;

import android.content.Context;
import android.util.Base64OutputStream;
import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import mu.a0;
import mu.t;
import org.json.JSONArray;
import org.json.JSONObject;
import wv.j;

/* JADX INFO: compiled from: DefaultHeartBeatController.java */
/* JADX INFO: loaded from: classes4.dex */
public class f implements i, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yv.b<p> f84697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f84698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yv.b<rw.i> f84699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<g> f84700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f84701e;

    private f(final Context context, final String str, Set<g> set, yv.b<rw.i> bVar, Executor executor) {
        this(new t(new yv.b() { // from class: wv.e
            @Override // yv.b
            public final Object get() {
                return f.d(context, str);
            }
        }), set, executor, bVar, context);
    }

    public static /* synthetic */ String c(f fVar) {
        String string;
        synchronized (fVar) {
            try {
                p pVar = fVar.f84697a.get();
                List<q> listG = pVar.g();
                pVar.f();
                JSONArray jSONArray = new JSONArray();
                for (int i11 = 0; i11 < listG.size(); i11++) {
                    q qVar = listG.get(i11);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", qVar.c());
                    jSONObject.put("dates", new JSONArray((Collection<?>) qVar.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes(Constants.ENCODING));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString(Constants.ENCODING);
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return string;
    }

    public static /* synthetic */ p d(Context context, String str) {
        return new p(context, str);
    }

    public static /* synthetic */ f e(a0 a0Var, mu.d dVar) {
        return new f((Context) dVar.a(Context.class), ((com.google.firebase.f) dVar.a(com.google.firebase.f.class)).o(), (Set<g>) dVar.c(g.class), (yv.b<rw.i>) dVar.d(rw.i.class), (Executor) dVar.g(a0Var));
    }

    public static /* synthetic */ Void f(f fVar) {
        synchronized (fVar) {
            fVar.f84697a.get().o(System.currentTimeMillis(), fVar.f84699c.get().a());
        }
        return null;
    }

    @NonNull
    public static mu.c<f> g() {
        final a0 a0VarA = a0.a(du.a.class, Executor.class);
        return mu.c.d(f.class, i.class, j.class).b(mu.q.k(Context.class)).b(mu.q.k(com.google.firebase.f.class)).b(mu.q.o(g.class)).b(mu.q.m(rw.i.class)).b(mu.q.l(a0VarA)).f(new mu.g() { // from class: wv.d
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return f.e(a0VarA, dVar);
            }
        }).d();
    }

    @Override // wv.i
    public sr.j<String> a() {
        return !j7.k.a(this.f84698b) ? sr.m.f("") : sr.m.c(this.f84701e, new Callable() { // from class: wv.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.c(this.f84693a);
            }
        });
    }

    @Override // wv.j
    @NonNull
    public synchronized j.a b(@NonNull String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        p pVar = this.f84697a.get();
        if (!pVar.m(jCurrentTimeMillis)) {
            return j.a.NONE;
        }
        pVar.k();
        return j.a.GLOBAL;
    }

    public sr.j<Void> h() {
        return this.f84700d.size() <= 0 ? sr.m.f(null) : !j7.k.a(this.f84698b) ? sr.m.f(null) : sr.m.c(this.f84701e, new Callable() { // from class: wv.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.f(this.f84692a);
            }
        });
    }

    f(yv.b<p> bVar, Set<g> set, Executor executor, yv.b<rw.i> bVar2, Context context) {
        this.f84697a = bVar;
        this.f84700d = set;
        this.f84701e = executor;
        this.f84699c = bVar2;
        this.f84698b = context;
    }
}
