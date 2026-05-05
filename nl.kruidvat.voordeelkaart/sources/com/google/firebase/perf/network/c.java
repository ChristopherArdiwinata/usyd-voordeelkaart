package com.google.firebase.perf.network;

import com.google.firebase.perf.util.l;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.util.List;
import java.util.Map;
import lw.g;

/* JADX INFO: compiled from: InstrURLConnectionBase.java */
/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final kw.a f19952f = kw.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f19953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f19954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19955c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f19956d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f19957e;

    public c(HttpURLConnection httpURLConnection, l lVar, g gVar) {
        this.f19953a = httpURLConnection;
        this.f19954b = gVar;
        this.f19957e = lVar;
        gVar.L(httpURLConnection.getURL().toString());
    }

    private void a0() {
        if (this.f19955c == -1) {
            this.f19957e.s();
            long jI = this.f19957e.i();
            this.f19955c = jI;
            this.f19954b.D(jI);
        }
        String strF = F();
        if (strF != null) {
            this.f19954b.y(strF);
        } else if (o()) {
            this.f19954b.y("POST");
        } else {
            this.f19954b.y("GET");
        }
    }

    public boolean A() {
        return this.f19953a.getInstanceFollowRedirects();
    }

    public long B() {
        a0();
        return this.f19953a.getLastModified();
    }

    public OutputStream C() throws IOException {
        try {
            OutputStream outputStream = this.f19953a.getOutputStream();
            return outputStream != null ? new nw.b(outputStream, this.f19954b, this.f19957e) : outputStream;
        } catch (IOException e11) {
            this.f19954b.J(this.f19957e.f());
            nw.d.d(this.f19954b);
            throw e11;
        }
    }

    public Permission D() throws IOException {
        try {
            return this.f19953a.getPermission();
        } catch (IOException e11) {
            this.f19954b.J(this.f19957e.f());
            nw.d.d(this.f19954b);
            throw e11;
        }
    }

    public int E() {
        return this.f19953a.getReadTimeout();
    }

    public String F() {
        return this.f19953a.getRequestMethod();
    }

    public Map<String, List<String>> G() {
        return this.f19953a.getRequestProperties();
    }

    public String H(String str) {
        return this.f19953a.getRequestProperty(str);
    }

    public int I() throws IOException {
        a0();
        if (this.f19956d == -1) {
            long jF = this.f19957e.f();
            this.f19956d = jF;
            this.f19954b.K(jF);
        }
        try {
            int responseCode = this.f19953a.getResponseCode();
            this.f19954b.z(responseCode);
            return responseCode;
        } catch (IOException e11) {
            this.f19954b.J(this.f19957e.f());
            nw.d.d(this.f19954b);
            throw e11;
        }
    }

    public String J() throws IOException {
        a0();
        if (this.f19956d == -1) {
            long jF = this.f19957e.f();
            this.f19956d = jF;
            this.f19954b.K(jF);
        }
        try {
            String responseMessage = this.f19953a.getResponseMessage();
            this.f19954b.z(this.f19953a.getResponseCode());
            return responseMessage;
        } catch (IOException e11) {
            this.f19954b.J(this.f19957e.f());
            nw.d.d(this.f19954b);
            throw e11;
        }
    }

    public URL K() {
        return this.f19953a.getURL();
    }

    public boolean L() {
        return this.f19953a.getUseCaches();
    }

    public void M(boolean z11) {
        this.f19953a.setAllowUserInteraction(z11);
    }

    public void N(int i11) {
        this.f19953a.setChunkedStreamingMode(i11);
    }

    public void O(int i11) {
        this.f19953a.setConnectTimeout(i11);
    }

    public void P(boolean z11) {
        this.f19953a.setDefaultUseCaches(z11);
    }

    public void Q(boolean z11) {
        this.f19953a.setDoInput(z11);
    }

    public void R(boolean z11) {
        this.f19953a.setDoOutput(z11);
    }

    public void S(int i11) {
        this.f19953a.setFixedLengthStreamingMode(i11);
    }

    public void T(long j11) {
        this.f19953a.setFixedLengthStreamingMode(j11);
    }

    public void U(long j11) {
        this.f19953a.setIfModifiedSince(j11);
    }

    public void V(boolean z11) {
        this.f19953a.setInstanceFollowRedirects(z11);
    }

    public void W(int i11) {
        this.f19953a.setReadTimeout(i11);
    }

    public void X(String str) throws ProtocolException {
        this.f19953a.setRequestMethod(str);
    }

    public void Y(String str, String str2) {
        if ("User-Agent".equalsIgnoreCase(str)) {
            this.f19954b.Q(str2);
        }
        this.f19953a.setRequestProperty(str, str2);
    }

    public void Z(boolean z11) {
        this.f19953a.setUseCaches(z11);
    }

    public void a(String str, String str2) {
        this.f19953a.addRequestProperty(str, str2);
    }

    public void b() throws IOException {
        if (this.f19955c == -1) {
            this.f19957e.s();
            long jI = this.f19957e.i();
            this.f19955c = jI;
            this.f19954b.D(jI);
        }
        try {
            this.f19953a.connect();
        } catch (IOException e11) {
            this.f19954b.J(this.f19957e.f());
            nw.d.d(this.f19954b);
            throw e11;
        }
    }

    public boolean b0() {
        return this.f19953a.usingProxy();
    }

    public void c() {
        this.f19954b.J(this.f19957e.f());
        this.f19954b.e();
        this.f19953a.disconnect();
    }

    public boolean d() {
        return this.f19953a.getAllowUserInteraction();
    }

    public int e() {
        return this.f19953a.getConnectTimeout();
    }

    public boolean equals(Object obj) {
        return this.f19953a.equals(obj);
    }

    public Object f() throws IOException {
        a0();
        this.f19954b.z(this.f19953a.getResponseCode());
        try {
            Object content = this.f19953a.getContent();
            if (content instanceof InputStream) {
                this.f19954b.E(this.f19953a.getContentType());
                return new nw.a((InputStream) content, this.f19954b, this.f19957e);
            }
            this.f19954b.E(this.f19953a.getContentType());
            this.f19954b.H(this.f19953a.getContentLength());
            this.f19954b.J(this.f19957e.f());
            this.f19954b.e();
            return content;
        } catch (IOException e11) {
            this.f19954b.J(this.f19957e.f());
            nw.d.d(this.f19954b);
            throw e11;
        }
    }

    public Object g(Class[] clsArr) throws IOException {
        a0();
        this.f19954b.z(this.f19953a.getResponseCode());
        try {
            Object content = this.f19953a.getContent(clsArr);
            if (content instanceof InputStream) {
                this.f19954b.E(this.f19953a.getContentType());
                return new nw.a((InputStream) content, this.f19954b, this.f19957e);
            }
            this.f19954b.E(this.f19953a.getContentType());
            this.f19954b.H(this.f19953a.getContentLength());
            this.f19954b.J(this.f19957e.f());
            this.f19954b.e();
            return content;
        } catch (IOException e11) {
            this.f19954b.J(this.f19957e.f());
            nw.d.d(this.f19954b);
            throw e11;
        }
    }

    public String h() {
        a0();
        return this.f19953a.getContentEncoding();
    }

    public int hashCode() {
        return this.f19953a.hashCode();
    }

    public int i() {
        a0();
        return this.f19953a.getContentLength();
    }

    public long j() {
        a0();
        return this.f19953a.getContentLengthLong();
    }

    public String k() {
        a0();
        return this.f19953a.getContentType();
    }

    public long l() {
        a0();
        return this.f19953a.getDate();
    }

    public boolean m() {
        return this.f19953a.getDefaultUseCaches();
    }

    public boolean n() {
        return this.f19953a.getDoInput();
    }

    public boolean o() {
        return this.f19953a.getDoOutput();
    }

    public InputStream p() {
        a0();
        try {
            this.f19954b.z(this.f19953a.getResponseCode());
        } catch (IOException unused) {
            f19952f.a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = this.f19953a.getErrorStream();
        return errorStream != null ? new nw.a(errorStream, this.f19954b, this.f19957e) : errorStream;
    }

    public long q() {
        a0();
        return this.f19953a.getExpiration();
    }

    public String r(int i11) {
        a0();
        return this.f19953a.getHeaderField(i11);
    }

    public String s(String str) {
        a0();
        return this.f19953a.getHeaderField(str);
    }

    public long t(String str, long j11) {
        a0();
        return this.f19953a.getHeaderFieldDate(str, j11);
    }

    public String toString() {
        return this.f19953a.toString();
    }

    public int u(String str, int i11) {
        a0();
        return this.f19953a.getHeaderFieldInt(str, i11);
    }

    public String v(int i11) {
        a0();
        return this.f19953a.getHeaderFieldKey(i11);
    }

    public long w(String str, long j11) {
        a0();
        return this.f19953a.getHeaderFieldLong(str, j11);
    }

    public Map<String, List<String>> x() {
        a0();
        return this.f19953a.getHeaderFields();
    }

    public long y() {
        return this.f19953a.getIfModifiedSince();
    }

    public InputStream z() throws IOException {
        a0();
        this.f19954b.z(this.f19953a.getResponseCode());
        this.f19954b.E(this.f19953a.getContentType());
        try {
            InputStream inputStream = this.f19953a.getInputStream();
            return inputStream != null ? new nw.a(inputStream, this.f19954b, this.f19957e) : inputStream;
        } catch (IOException e11) {
            this.f19954b.J(this.f19957e.f());
            nw.d.d(this.f19954b);
            throw e11;
        }
    }
}
