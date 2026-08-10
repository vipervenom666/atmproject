package com.example.atm.domain;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
public record Money(BigDecimal amount) implements Comparable<Money>{
 public static final Money ZERO=new Money(BigDecimal.ZERO);
 public Money{
  Objects.requireNonNull(amount);
  if(amount.scale()>2) throw new IllegalArgumentException("Money may have at most 2 decimal places");
  amount=amount.setScale(2,RoundingMode.UNNECESSARY);
 }
 public static Money of(String v){return new Money(new BigDecimal(v));}
 public Money add(Money o){return new Money(amount.add(o.amount));}
 public Money subtract(Money o){return new Money(amount.subtract(o.amount));}
 public boolean isZero(){return amount.compareTo(BigDecimal.ZERO)==0;}
 public boolean isPositive(){return amount.compareTo(BigDecimal.ZERO)>0;}
 public boolean isNegative(){return amount.compareTo(BigDecimal.ZERO)<0;}
 public boolean isGreaterThan(Money o){return compareTo(o)>0;}
 public String formatted(){return amount.toPlainString();}
 public int compareTo(Money o){return amount.compareTo(o.amount);}
}
