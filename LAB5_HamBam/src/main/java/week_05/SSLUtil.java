package week_05; 
import java.math.BigInteger; 
import java.security.KeyPair; 
import java.security.KeyPairGenerator; 
import java.security.MessageDigest; 
import java.security.SecureRandom; 
import java.security.cert.X509Certificate; 
import java.time.Instant; 
import java.util.Base64; 
import java.util.Date; 
import org.bouncycastle.asn1.x500.X500Name; 
import org.bouncycastle.asn1.x500.X500NameBuilder; 
import org.bouncycastle.asn1.x500.style.BCStyle; 
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter; 
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder; 
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder; 
/** 
* Bài 5.4 - Tạo chứng chỉ X.509 TỰ KÝ (self-signed): cặp khóa RSA 2048 bit, chữ ký SHA256withRSA,  hạn 365 ngày. 
* Dùng thư viện BouncyCastle (bcpkix). Chỉ để học - chứng chỉ thật do CA cấp.
*/ 
public final class SSLUtil { 
 private SSLUtil() { 
 } 
 public static X509Certificate generate(String cn, String o, String ou, String l, String st,  String c) throws Exception { 
 if (cn.isBlank()) { 
 throw new IllegalArgumentException("CN (Common Name) không được để trống.");  } 
 if (!c.isBlank() && !c.trim().matches("[A-Za-z]{2}")) { 
 throw new IllegalArgumentException("C (Country) phải là mã 2 chữ cái, ví dụ VN.");  } 
 KeyPairGenerator gen = KeyPairGenerator.getInstance("RSA"); 
 gen.initialize(2048); 
 KeyPair kp = gen.generateKeyPair(); // 1) cặp khóa RSA
 X500NameBuilder dn = new X500NameBuilder(BCStyle.INSTANCE); // 2) tên chủ thể
 dn.addRDN(BCStyle.CN, cn.trim()); 
 add(dn, BCStyle.O, o); 
 add(dn, BCStyle.OU, ou); 
 add(dn, BCStyle.L, l); 
 add(dn, BCStyle.ST, st); 
 add(dn, BCStyle.C, c.toUpperCase()); 
 X500Name name = dn.build(); 
 Instant now = Instant.now(); 
 BigInteger serial = new BigInteger(64, new SecureRandom()).setBit(63);  JcaX509v3CertificateBuilder builder = new JcaX509v3CertificateBuilder(name, serial, //  tự ký: issuer = subject 
 Date.from(now.minusSeconds(60)), Date.from(now.plusSeconds(365L * 24 * 3600)), name,  kp.getPublic()); 
 X509Certificate cert = new JcaX509CertificateConverter() 
 .getCertificate(builder.build(new  
JcaContentSignerBuilder("SHA256withRSA").build(kp.getPrivate()))); // 3) ký 
 cert.verify(kp.getPublic()); // 4) tự kiểm tra chữ ký
 return cert; 
 } 
 private static void add(X500NameBuilder b, org.bouncycastle.asn1.ASN1ObjectIdentifier oid,  String v) { 
 if (v != null && !v.isBlank()) { 
 b.addRDN(oid, v.trim()); 
 } 
 }
public static String describe(X509Certificate c) throws Exception {return "Subject: "+c.getSubjectX500Principal()+"\nIssuer: "+c.getIssuerX500Principal()+"\nSerial: "+c.getSerialNumber().toString(16)+"\nValid from: "+c.getNotBefore()+"\nValid to: "+c.getNotAfter()+"\nSignature: "+c.getSigAlgName()+"\nPublic key: RSA 2048 bit\nSHA-256: "+HashUtil.toHex(MessageDigest.getInstance("SHA-256").digest(c.getEncoded()));} public static String toPem(X509Certificate c) throws Exception {return "-----BEGIN CERTIFICATE-----\n"+Base64.getMimeEncoder(64,new byte[]{10}).encodeToString(c.getEncoded())+"\n-----END CERTIFICATE-----\n";} }