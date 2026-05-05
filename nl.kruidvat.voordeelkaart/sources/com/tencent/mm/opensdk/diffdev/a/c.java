package com.tencent.mm.opensdk.diffdev.a;

import android.os.AsyncTask;
import com.tencent.mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.mm.opensdk.diffdev.OAuthListener;

/* JADX INFO: loaded from: classes5.dex */
class c extends AsyncTask<Void, Void, a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f21609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f21610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OAuthListener f21611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21612d;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public OAuthErrCode f21613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f21614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21615c;

        a() {
        }
    }

    public c(String str, OAuthListener oAuthListener) {
        this.f21609a = str;
        this.f21611c = oAuthListener;
        this.f21610b = String.format("https://long.open.weixin.qq.com/connect/l/qrconnect?f=json&uuid=%s", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf A[Catch: Exception -> 0x00c4, TryCatch #1 {Exception -> 0x00c4, blocks: (B:20:0x008b, B:22:0x009a, B:26:0x00b3, B:28:0x00b7, B:31:0x00c6, B:35:0x00d1, B:32:0x00c9, B:33:0x00cc, B:34:0x00cf), top: B:66:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0161 A[SYNTHETIC] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected com.tencent.mm.opensdk.diffdev.a.c.a doInBackground(java.lang.Void[] r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.opensdk.diffdev.a.c.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(a aVar) {
        a aVar2 = aVar;
        this.f21611c.onAuthFinish(aVar2.f21613a, aVar2.f21614b);
    }
}
