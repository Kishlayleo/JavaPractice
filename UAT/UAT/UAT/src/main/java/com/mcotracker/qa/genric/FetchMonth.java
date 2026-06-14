
package com.mcotracker.qa.genric;

import java.time.ZoneId;
import java.util.Date;

public class FetchMonth
{
public static int currentMonth()
{
return new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDate().getMonthValue();

}
}