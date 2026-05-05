package in;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.g;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import fo.c;
import fo.k;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import pn.h;
import ve0.b0;
import ve0.d0;
import ve0.e;
import ve0.e0;
import ve0.f;

/* JADX INFO: compiled from: OkHttpStreamFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements d<InputStream>, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.a f38600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f38601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f38602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e0 f38603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d.a<? super InputStream> f38604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile e f38605f;

    public a(e.a aVar, h hVar) {
        this.f38600a = aVar;
        this.f38601b = hVar;
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        try {
            InputStream inputStream = this.f38602c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        e0 e0Var = this.f38603d;
        if (e0Var != null) {
            e0Var.close();
        }
        this.f38604e = null;
    }

    @Override // ve0.f
    public void c(@NonNull e eVar, @NonNull IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.f38604e.c(iOException);
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        e eVar = this.f38605f;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // ve0.f
    public void d(@NonNull e eVar, @NonNull d0 d0Var) {
        this.f38603d = d0Var.getBody();
        if (!d0Var.x0()) {
            this.f38604e.c(new HttpException(d0Var.getMessage(), d0Var.getCode()));
            return;
        }
        InputStream inputStreamF = c.f(this.f38603d.e(), ((e0) k.e(this.f38603d)).getContentLength());
        this.f38602c = inputStreamF;
        this.f38604e.d(inputStreamF);
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public jn.a e() {
        return jn.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(@NonNull g gVar, @NonNull d.a<? super InputStream> aVar) {
        b0.a aVarK = new b0.a().k(this.f38601b.h());
        for (Map.Entry<String, String> entry : this.f38601b.e().entrySet()) {
            aVarK.a(entry.getKey(), entry.getValue());
        }
        b0 b0VarB = aVarK.b();
        this.f38604e = aVar;
        this.f38605f = this.f38600a.a(b0VarB);
        FirebasePerfOkHttpClient.enqueue(this.f38605f, this);
    }
}
