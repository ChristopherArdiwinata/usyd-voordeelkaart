package u9;

import com.adyen.threeds2.R;
import ga.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import u9.a;
import u9.t;
import u9.x;

/* JADX INFO: compiled from: RoomConnectionManager.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u0002>?B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0006\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JB\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0016H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0010¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u000eJ\r\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#R\u001a\u0010(\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R \u00103\u001a\b\u0012\u0004\u0012\u00020.0-8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u0004\u0018\u00010\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lu9/p;", "Lu9/a;", "Lu9/c;", "config", "Lu9/x;", "openDelegate", "<init>", "(Lu9/c;Lu9/x;)V", "Lkotlin/Function1;", "Lga/d;", "supportOpenHelperFactory", "(Lu9/c;Lz30/l;)V", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()V", "Lga/c;", "onOpen", "I", "(Lu9/c;Lz30/l;)Lu9/c;", "R", "", "isReadOnly", "Lkotlin/Function2;", "Lu9/d0;", "Lkotlin/coroutines/Continuation;", "", "block", "K", "(ZLz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fileName", "A", "(Ljava/lang/String;)Ljava/lang/String;", "F", "J", "()Z", "d", "Lu9/c;", "o", "()Lu9/c;", "configuration", "e", "Lu9/x;", "r", "()Lu9/x;", "", "Lu9/t$b;", "f", "Ljava/util/List;", "n", "()Ljava/util/List;", "callbacks", "Lw9/b;", "g", "Lw9/b;", "connectionPool", "h", "Lga/c;", "supportDatabase", "G", "()Lga/d;", "supportOpenHelper", "b", "a", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p extends u9.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final u9.c configuration;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final x openDelegate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<t.b> callbacks;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final w9.b connectionPool;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private ga.c supportDatabase;

    /* JADX INFO: compiled from: RoomConnectionManager.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Lu9/p$a;", "Lu9/x;", "<init>", "()V", "Lfa/b;", "connection", "Ll30/j0;", "f", "(Lfa/b;)V", "i", "Lu9/x$a;", "j", "(Lfa/b;)Lu9/x$a;", "h", "g", "a", "b", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a extends x {
        public a() {
            super(-1, "", "");
        }

        @Override // u9.x
        public void a(fa.b connection) {
            kotlin.jvm.internal.s.i(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // u9.x
        public void b(fa.b connection) {
            kotlin.jvm.internal.s.i(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // u9.x
        public void f(fa.b connection) {
            kotlin.jvm.internal.s.i(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // u9.x
        public void g(fa.b connection) {
            kotlin.jvm.internal.s.i(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // u9.x
        public void h(fa.b connection) {
            kotlin.jvm.internal.s.i(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // u9.x
        public void i(fa.b connection) {
            kotlin.jvm.internal.s.i(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // u9.x
        public x.a j(fa.b connection) {
            kotlin.jvm.internal.s.i(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    /* JADX INFO: compiled from: RoomConnectionManager.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lu9/p$b;", "Lga/d$a;", "", "version", "<init>", "(Lu9/p;I)V", "Lga/c;", "db", "Ll30/j0;", "d", "(Lga/c;)V", "oldVersion", "newVersion", "g", "(Lga/c;II)V", "e", "f", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class b extends d.a {
        public b(int i11) {
            super(i11);
        }

        @Override // ga.d.a
        public void d(ga.c db2) {
            kotlin.jvm.internal.s.i(db2, "db");
            p.this.x(new x9.a(db2));
        }

        @Override // ga.d.a
        public void e(ga.c db2, int oldVersion, int newVersion) {
            kotlin.jvm.internal.s.i(db2, "db");
            g(db2, oldVersion, newVersion);
        }

        @Override // ga.d.a
        public void f(ga.c db2) {
            kotlin.jvm.internal.s.i(db2, "db");
            p.this.z(new x9.a(db2));
            p.this.supportDatabase = db2;
        }

        @Override // ga.d.a
        public void g(ga.c db2, int oldVersion, int newVersion) {
            kotlin.jvm.internal.s.i(db2, "db");
            p.this.y(new x9.a(db2), oldVersion, newVersion);
        }
    }

    /* JADX INFO: compiled from: RoomConnectionManager.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"u9/p$c", "Lu9/t$b;", "Lga/c;", "db", "Ll30/j0;", "f", "(Lga/c;)V", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends t.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<ga.c, j0> f75532a;

        /* JADX WARN: Multi-variable type inference failed */
        c(z30.l<? super ga.c, j0> lVar) {
            this.f75532a = lVar;
        }

        @Override // u9.t.b
        public void f(ga.c db2) {
            kotlin.jvm.internal.s.i(db2, "db");
            this.f75532a.invoke(db2);
        }
    }

    public p(u9.c config, x openDelegate) {
        kotlin.jvm.internal.s.i(config, "config");
        kotlin.jvm.internal.s.i(openDelegate, "openDelegate");
        this.configuration = config;
        this.openDelegate = openDelegate;
        List<t.b> list = config.callbacks;
        this.callbacks = list == null ? kotlin.collections.u.n() : list;
        fa.c cVar = config.sqliteDriver;
        if (cVar != null) {
            this.connectionPool = config.name == null ? w9.h.b(new a.b(this, cVar), ":memory:") : w9.h.a(new a.b(this, cVar), config.name, p(config.journalMode), q(config.journalMode));
        } else {
            if (config.sqliteOpenHelperFactory == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            this.connectionPool = new x9.b(new x9.c(config.sqliteOpenHelperFactory.a(d.b.INSTANCE.a(config.context).d(config.name).c(new b(openDelegate.getVersion())).b())));
        }
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(p pVar, ga.c db2) {
        kotlin.jvm.internal.s.i(db2, "db");
        pVar.supportDatabase = db2;
        return j0.f45804a;
    }

    private final void H() {
        boolean z11 = getConfiguration().journalMode == t.d.WRITE_AHEAD_LOGGING;
        ga.d dVarG = G();
        if (dVarG != null) {
            dVarG.setWriteAheadLoggingEnabled(z11);
        }
    }

    private final u9.c I(u9.c cVar, z30.l<? super ga.c, j0> lVar) {
        List<t.b> listN = cVar.callbacks;
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        return u9.c.b(cVar, null, null, null, null, kotlin.collections.u.Q0(listN, new c(lVar)), false, null, null, null, null, false, false, null, null, null, null, null, null, null, false, null, null, 4194287, null);
    }

    @Override // u9.a
    public String A(String fileName) {
        kotlin.jvm.internal.s.i(fileName, "fileName");
        if (kotlin.jvm.internal.s.e(fileName, ":memory:")) {
            return fileName;
        }
        String absolutePath = getConfiguration().context.getDatabasePath(fileName).getAbsolutePath();
        kotlin.jvm.internal.s.f(absolutePath);
        return absolutePath;
    }

    public final void F() {
        this.connectionPool.close();
    }

    public final ga.d G() {
        x9.c supportDriver;
        w9.b bVar = this.connectionPool;
        x9.b bVar2 = bVar instanceof x9.b ? (x9.b) bVar : null;
        if (bVar2 == null || (supportDriver = bVar2.getSupportDriver()) == null) {
            return null;
        }
        return supportDriver.getOpenHelper();
    }

    public final boolean J() {
        ga.c cVar = this.supportDatabase;
        if (cVar != null) {
            return cVar.isOpen();
        }
        return false;
    }

    public <R> Object K(boolean z11, z30.p<? super d0, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        return this.connectionPool.g0(z11, pVar, continuation);
    }

    @Override // u9.a
    protected List<t.b> n() {
        return this.callbacks;
    }

    @Override // u9.a
    /* JADX INFO: renamed from: o, reason: from getter */
    protected u9.c getConfiguration() {
        return this.configuration;
    }

    @Override // u9.a
    /* JADX INFO: renamed from: r, reason: from getter */
    protected x getOpenDelegate() {
        return this.openDelegate;
    }

    public p(u9.c config, z30.l<? super u9.c, ? extends ga.d> supportOpenHelperFactory) {
        kotlin.jvm.internal.s.i(config, "config");
        kotlin.jvm.internal.s.i(supportOpenHelperFactory, "supportOpenHelperFactory");
        this.configuration = config;
        this.openDelegate = new a();
        List<t.b> list = config.callbacks;
        this.callbacks = list == null ? kotlin.collections.u.n() : list;
        this.connectionPool = new x9.b(new x9.c(supportOpenHelperFactory.invoke(I(config, new z30.l() { // from class: u9.o
            @Override // z30.l
            public final Object invoke(Object obj) {
                return p.D(this.f75525a, (ga.c) obj);
            }
        }))));
        H();
    }
}
