package com.finnomo.mw.utility;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtilsBean;
import org.apache.commons.beanutils.ConvertUtilsBean;
import org.apache.commons.beanutils.PropertyUtilsBean;
import org.springframework.beans.BeanUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Slf4j
public class NonNullBeanUtil {

	private NonNullBeanUtil() {
	}

	public static void copyProperties(Object source, Object destination) {
		try {
			NonNullBeanUtilsBean.getInstance().copyProperties(destination, source);
		} catch (IllegalAccessException | InvocationTargetException e) {
			log.info("error: while copying: {}", e.getMessage());
		}
	}

	public static Map<String, Object> describe(final Object bean) {
		Map<String, Object> nonNullFields = new HashMap<>();
		try {
			Class<?> clazz = bean.getClass();
			Field[] fields = clazz.getDeclaredFields();
			for (Field field : fields) {
				field.setAccessible(true);
				Object value = field.get(bean);
				if (value != null)
					nonNullFields.put(field.getName(), value);
			}
		} catch (Exception e) {
			log.error("error is describing: {}", e.getMessage());
		}
		return nonNullFields;
	}

	private static class NonNullBeanUtilsBean extends BeanUtilsBean {

		private static NonNullBeanUtilsBean nonNullBeanUtilsBean;

		NonNullBeanUtilsBean() {
			super(new ConvertUtilsBean(), new PropertyUtilsBean() {
				@Override
				public PropertyDescriptor[] getPropertyDescriptors(Class<?> beanClass) {
					return BeanUtils.getPropertyDescriptors(beanClass);
				}

				@Override
				public PropertyDescriptor getPropertyDescriptor(Object bean, String name)
						throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
					return BeanUtils.getPropertyDescriptor(bean.getClass(), name);
				}
			});
		}

		public static NonNullBeanUtilsBean getInstance() {
			if (nonNullBeanUtilsBean == null) {
				nonNullBeanUtilsBean = new NonNullBeanUtilsBean();
			}
			return nonNullBeanUtilsBean;
		}

		@Override
		public void copyProperty(Object bean, String name, Object value)
				throws IllegalAccessException, InvocationTargetException {
			if (value == null)
				return;
			super.copyProperty(bean, name, value);
		}
	}
}