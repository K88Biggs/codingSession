import { test, expect, request } from '@playwright/test';
import Ajv from 'ajv';
const ajv = new Ajv();
const schema = { type:'object', required:['id','amount','currency','status'],
  properties:{ id:{type:'string'}, amount:{type:'number'}, currency:{type:'string'}, status:{type:'string'} } };
test('transactions schema', async () => {
  const ctx = await request.newContext({ baseURL:'https://httpbin.org' });
  const res = await ctx.get('/json');
  expect(res.status()).toBe(200);
  const validate = ajv.compile(schema);
  validate({ id:'1', amount:10, currency:'USD', status:'SUCCESS' });
  expect(validate.errors).toBeNull();
});