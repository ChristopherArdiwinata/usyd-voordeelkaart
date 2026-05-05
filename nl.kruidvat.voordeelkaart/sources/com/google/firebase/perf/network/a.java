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

/* JADX INFO: compiled from: InstrHttpURLConnection.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends HttpURLConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f19949a;

    a(HttpURLConnection httpURLConnection, l lVar, g gVar) {
        super(httpURLConnection.getURL());
        this.f19949a = new c(httpURLConnection, lVar, gVar);
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f19949a.a(str, str2);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        this.f19949a.b();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        this.f19949a.c();
    }

    public boolean equals(Object obj) {
        return this.f19949a.equals(obj);
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f19949a.d();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f19949a.e();
    }

    @Override // java.net.URLConnection
    public Object getContent() throws IOException {
        return this.f19949a.f();
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        return this.f19949a.h();
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.f19949a.i();
    }

    @Override // java.net.URLConnection
    public long getContentLengthLong() {
        return this.f19949a.j();
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return this.f19949a.k();
    }

    @Override // java.net.URLConnection
    public long getDate() {
        return this.f19949a.l();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f19949a.m();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f19949a.n();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f19949a.o();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return this.f19949a.p();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        return this.f19949a.q();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i11) {
        return this.f19949a.r(i11);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j11) {
        return this.f19949a.t(str, j11);
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i11) {
        return this.f19949a.u(str, i11);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i11) {
        return this.f19949a.v(i11);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldLong(String str, long j11) {
        return this.f19949a.w(str, j11);
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        return this.f19949a.x();
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        return this.f19949a.y();
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        return this.f19949a.z();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f19949a.A();
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        return this.f19949a.B();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        return this.f19949a.C();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() throws IOException {
        return this.f19949a.D();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f19949a.E();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f19949a.F();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return this.f19949a.G();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f19949a.H(str);
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        return this.f19949a.I();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        return this.f19949a.J();
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f19949a.K();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f19949a.L();
    }

    public int hashCode() {
        return this.f19949a.hashCode();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z11) {
        this.f19949a.M(z11);
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i11) {
        this.f19949a.N(i11);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i11) {
        this.f19949a.O(i11);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z11) {
        this.f19949a.P(z11);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z11) {
        this.f19949a.Q(z11);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z11) {
        this.f19949a.R(z11);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i11) {
        this.f19949a.S(i11);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j11) {
        this.f19949a.U(j11);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z11) {
        this.f19949a.V(z11);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i11) {
        this.f19949a.W(i11);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        this.f19949a.X(str);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f19949a.Y(str, str2);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z11) {
        this.f19949a.Z(z11);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f19949a.toString();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f19949a.b0();
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) throws IOException {
        return this.f19949a.g(clsArr);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return this.f19949a.s(str);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j11) {
        this.f19949a.T(j11);
    }
}
