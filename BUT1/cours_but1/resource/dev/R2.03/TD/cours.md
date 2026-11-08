
```java
void testCasNomMeth(...,...,boolean casErr){
  try{
    //appel méthode
    monObj.meth(...);
    if(!casErr) SOP ("testRéussi");
    else SOP("Echec du test");
  }catch (uneException e){
    if(casErr) SOP ("TestRéussi");
    else SOP ("Echec du test");
  }
}

```

```bash
java -ea
```
pour lancer avecs les assert

