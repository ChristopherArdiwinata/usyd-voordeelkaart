package qy;

import android.content.Context;
import com.neolane.android.v1.NeolaneException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: NeolaneAsyncRunner.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private qy.b f63849a;

    /* JADX INFO: compiled from: NeolaneAsyncRunner.java */
    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f63850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f63851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f63852c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f63853d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC0993c f63854e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f63855f;

        a(String str, String str2, Map map, Context context, InterfaceC0993c interfaceC0993c, Object obj) {
            this.f63850a = str;
            this.f63851b = str2;
            this.f63852c = map;
            this.f63853d = context;
            this.f63854e = interfaceC0993c;
            this.f63855f = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                c.this.f63849a.m(this.f63850a, this.f63851b, this.f63852c, this.f63853d);
                this.f63854e.a(null, this.f63855f);
            } catch (NeolaneException e11) {
                this.f63854e.b(e11, this.f63855f);
            } catch (IOException e12) {
                this.f63854e.c(e12, this.f63855f);
            }
        }
    }

    /* JADX INFO: compiled from: NeolaneAsyncRunner.java */
    class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f63857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f63858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC0993c f63859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f63860d;

        b(Integer num, String str, InterfaceC0993c interfaceC0993c, Object obj) {
            this.f63857a = num;
            this.f63858b = str;
            this.f63859c = interfaceC0993c;
            this.f63860d = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                c.this.f63849a.l(this.f63857a, this.f63858b);
                this.f63859c.a(null, this.f63860d);
            } catch (NeolaneException e11) {
                this.f63859c.b(e11, this.f63860d);
            } catch (IOException e12) {
                this.f63859c.c(e12, this.f63860d);
            }
        }
    }

    /* JADX INFO: renamed from: qy.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NeolaneAsyncRunner.java */
    public interface InterfaceC0993c {
        void a(String str, Object obj);

        void b(NeolaneException neolaneException, Object obj);

        void c(IOException iOException, Object obj);
    }

    public c(qy.b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("You must give a valid Neolane instance");
        }
        this.f63849a = bVar;
    }

    public void b(Integer num, String str, InterfaceC0993c interfaceC0993c) {
        c(num, str, interfaceC0993c, null);
    }

    public void c(Integer num, String str, InterfaceC0993c interfaceC0993c, Object obj) {
        new b(num, str, interfaceC0993c, obj).start();
    }

    public void d(String str, String str2, Map<String, Object> map, Context context, InterfaceC0993c interfaceC0993c) {
        e(str, str2, map, context, interfaceC0993c, null);
    }

    public void e(String str, String str2, Map<String, Object> map, Context context, InterfaceC0993c interfaceC0993c, Object obj) {
        new a(str, str2, map, context, interfaceC0993c, obj).start();
    }
}
